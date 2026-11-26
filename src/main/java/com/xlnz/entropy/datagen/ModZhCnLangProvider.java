package com.xlnz.entropy.datagen;

import com.xlnz.entropy.Entropy;
import com.xlnz.entropy.block.ModBlocks;
import com.xlnz.entropy.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, Entropy.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.entropy_tab", "熵");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_1.get(), "初级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_2.get(), "中级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_3.get(), "高级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_4.get(), "超级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_5.get(), "终极数量升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_1.get(), "初级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_2.get(), "中级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_3.get(), "高级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_4.get(), "超级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_5.get(), "终极槽位升级");
        add(ModItems.ENTROPY.get(),  "熵");
        add(ModItems.HALO.get(), "熵环");
        add(ModBlocks.ENTROPY_BLOCK.get(), "熵立方");
        add(ModBlocks.ENTROPY_GENERATOR.get(), "熵发生器");
    }
}
