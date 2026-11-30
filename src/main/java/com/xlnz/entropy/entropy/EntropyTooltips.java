package com.xlnz.entropy.entropy;

import com.xlnz.entropy.Entropy;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;
import java.util.Locale;

@EventBusSubscriber(modid = Entropy.MOD_ID)
public class EntropyTooltips {
    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        double value = EntropyDissolution.getValue(event.getItemStack());
        if(value <= 0.0) {
            return;
        }
        Component line = Component.translatable("tooltip.entropy.items1", format(value)).withColor(0x406dbc);
        List<Component> tooltip = event.getToolTip();
        tooltip.add(componentsStart(tooltip), line);
    }

    private static int componentsStart(List<Component> tooltip) {
        TextColor darkGray = TextColor.fromLegacyFormat(ChatFormatting.DARK_GRAY);
        for (int i = 0; i < tooltip.size(); i++) {
            if (darkGray.equals(tooltip.get(i).getStyle().getColor())) {
                return i;
            }
        }
        return tooltip.size();
    }
    
    private static String format(double value) {
        if (value == Math.floor(value)) {
            return String.valueOf((long) value);
        }
        return String.format(Locale.ROOT, "%.1f", value);
    }
}
