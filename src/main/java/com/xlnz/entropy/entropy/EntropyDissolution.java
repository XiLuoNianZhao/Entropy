package com.xlnz.entropy.entropy;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xlnz.entropy.Entropy;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.event.AddReloadListenerEvent;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 熵化表。
 * 不登记 ≠ 物品不含熵，只代表其熵释放效率低于机器处理阈值。
 * 覆盖表 > 内置物品 > 内置标签 > 拒绝。
 */
public class EntropyDissolution extends SimplePreparableReloadListener<EntropyDissolution.Parsed> {

    /** config/entropy/entropy-dissolutions.json 玩家手改的 */
    private static final Path FILE = FMLPaths.CONFIGDIR.get().resolve("entropy").resolve("entropy-dissolutions.json");
    
    public record Parsed(Map<ResourceLocation, Double> items, List<Map.Entry<TagKey<Item>, Double>> tags) {}
    
    /** 物品 */
    private static Map<ResourceLocation, Double> overrides = Map.of();
    /** 标签 */
    private static List<Map.Entry<TagKey<Item>, Double>> tagOverrides = List.of();
    
    
    /** 内置物品值表 */
    private static final Map<ResourceLocation, Double> BUILTIN_ITEMS = Map.ofEntries(
            Map.entry(ResourceLocation.withDefaultNamespace("coal"), 10.0),
            Map.entry(ResourceLocation.withDefaultNamespace("charcoal"), 10.0),
            Map.entry(ResourceLocation.withDefaultNamespace("copper_ingot"), 15.0),
            Map.entry(ResourceLocation.withDefaultNamespace("iron_ingot"), 30.0),
            Map.entry(ResourceLocation.withDefaultNamespace("gold_ingot"), 50.0),
            Map.entry(ResourceLocation.withDefaultNamespace("netherite_ingot"), 200.0),
            
            Map.entry(ResourceLocation.fromNamespaceAndPath(Entropy.MOD_ID, "entropy"), 1000.0)
    );

    private static final List<Map.Entry<TagKey<Item>, Double>> BUILTIN_TAGS = List.of(
            tagValue("minecraft", "logs", 20.0),
            tagValue("c", "ingots", 20.0)
    );

    private static Map.Entry<TagKey<Item>, Double> tagValue(String namespace, String path, double value) {
        return Map.entry(
                TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(namespace, path)),
                value
        );
    }
    
    /** 在 Entropy 主类里注册：NeoForge.EVENT_BUS.addListener(EntropyValues::onAddReloadListener); */
    public static void onAddReloadListener(AddReloadListenerEvent event) {
        event.addListener(new EntropyDissolution());
    }
    
    @Override
    protected Parsed prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
        Map<ResourceLocation, Double> items = new HashMap<>();
        List<Map.Entry<TagKey<Item>, Double>> tags = new ArrayList<>();
        if (!Files.exists(FILE)) {
            Entropy.LOGGER.info("熵化覆盖表不存在（{}），自动生成空表", FILE);
            writeDefaultFile();
            return new Parsed(items, tags);
        }
        try {
            String text = Files.readString(FILE, StandardCharsets.UTF_8);
            JsonObject root = GsonHelper.parse(text);
            JsonObject entries = GsonHelper.getAsJsonObject(root, "entries", new JsonObject());
            for (Map.Entry<String, JsonElement> entry : entries.entrySet()) {
                String rawKey = entry.getKey();
                double value = GsonHelper.convertToDouble(entry.getValue(), rawKey);
                if (value <= 0.0) {
                    Entropy.LOGGER.warn("熵化覆盖表：{} 的熵化 {} 不是正数，忽略", rawKey, value);
                    continue;
                }
                if (rawKey.startsWith("#")) {
                    ResourceLocation tagId = ResourceLocation.tryParse(rawKey.substring(1));
                    if (tagId == null) {
                        Entropy.LOGGER.warn("熵化覆盖表：忽略非法标签 id \"{}\"", rawKey);
                        continue;
                    }
                    tags.add(Map.entry(TagKey.create(Registries.ITEM, tagId), value));
                } else {
                    ResourceLocation id = ResourceLocation.tryParse(rawKey);
                    if (id == null) {
                        Entropy.LOGGER.warn("熵化覆盖表：忽略非法物品 id \"{}\"", rawKey);
                        continue;
                    }
                    items.put(id, value);
                }
            }
        } catch (IOException | RuntimeException ex) {
            Entropy.LOGGER.warn("熵化覆盖表解析失败（{}），本次按空表处理", FILE, ex);
            return new Parsed(new HashMap<>(), new ArrayList<>());
        }
        return new Parsed(items, tags);
    }
    
    @Override
    protected void apply(Parsed parsed, ResourceManager resourceManager, ProfilerFiller profiler) {
        overrides = Map.copyOf(parsed.items());
        tagOverrides = List.copyOf(parsed.tags());
        Entropy.LOGGER.info("熵化覆盖表：载入 {} 条物品，{} 条标签", overrides.size(), tagOverrides.size());
    }
    
    public static double getValue(ItemStack stack) {
        if (stack.isEmpty()) {
            return 0.0;
        }
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        
        Double item = overrides.get(id);
        if (item != null) {
            return item;
        }

        Double jsonTag = lastMatch(tagOverrides, stack);
        if (jsonTag != null) {
            return jsonTag;
        }

        Double builtinItem = BUILTIN_ITEMS.get(id);
        if (builtinItem != null) {
            return builtinItem;
        }

        Double builtinTag = lastMatch(BUILTIN_TAGS, stack);
        if (builtinTag != null) {
            return builtinTag;
        }

        return 0.0;
    }

    private static Double lastMatch(List<Map.Entry<TagKey<Item>, Double>> table, ItemStack stack) {
        Double found = null;
        for (Map.Entry<TagKey<Item>, Double> entry : table) {
            if (stack.is(entry.getKey())) {
                found = entry.getValue();
            }
        }
        return found;
    }
    
    private static void writeDefaultFile() {
        try {
            Files.createDirectories(FILE.getParent());
            String defaultJson = """
                    {
                        "comment": "熵化覆盖表：给单个物品或标签指定熵化。删掉某一行则代表该行相关的物品或标签回到标签档位默认。靠后的优先。改完执行 /reload。",
                        "entries": {
                        }
                    }
                    """;
            Files.writeString(FILE, defaultJson, StandardCharsets.UTF_8);
        } catch (IOException e) {
            Entropy.LOGGER.warn("熵化覆盖表生成失败（{}），本次按空表处理", FILE, e);
        }
    }

}
