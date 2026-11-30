package com.xlnz.entropy.datagen;

import com.xlnz.entropy.Entropy;
import com.xlnz.entropy.block.ModBlocks;
import com.xlnz.entropy.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output) {
        super(output, Entropy.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        
        add(ModItems.STORAGE_CAPACITY_UPGRADE_1.get(), "Basic Capacity Upgrade");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_2.get(), "Advanced Capacity Upgrade");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_3.get(), "Expert Capacity Upgrade");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_4.get(), "Super Capacity Upgrade");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_5.get(), "Ultimate Capacity Upgrade");
        add(ModItems.STORAGE_SLOT_UPGRADE_1.get(), "Basic Slot Upgrade");
        add(ModItems.STORAGE_SLOT_UPGRADE_2.get(), "Advanced Slot Upgrade");
        add(ModItems.STORAGE_SLOT_UPGRADE_3.get(), "Expert Slot Upgrade");
        add(ModItems.STORAGE_SLOT_UPGRADE_4.get(), "Super Slot Upgrade");
        add(ModItems.STORAGE_SLOT_UPGRADE_5.get(), "Ultimate Slot Upgrade");
        add(ModItems.ENTROPY.get(),  "Entropy");
        add(ModItems.HALO.get(), "Entropy Halo");
        add(ModBlocks.ENTROPY_BLOCK.get(), "Entropy Cube");
        add(ModBlocks.ENTROPY_GENERATOR.get(), "Entropy Generator");
        add(ModBlocks.ENTROPY_STORAGE.get(), "Entropy Storage");
        add("itemGroup.entropy_tab", "Entropy");
        add("key.categories.entropy", "Entropy");
        add("key.entropy.annihilate", "Annihilate");
        add("message.entropy.halo.cooldown", "Annihilate recharging, %s s left");
        add("tooltip.entropy.halo.active", "Awakened");
        add("tooltip.entropy.halo.noactive", "Dormant — right-click in hand to awaken");
        add("tooltip.entropy.halo.notice", "It cannot be deactivated");
        add("tooltip.entropy.halo.msg1", "Across ten thousand years, to the very last end");
        add("tooltip.entropy.halo.msg2", "When you have crossed the heat death, you will know eternity in an instant");
        add("tooltip.entropy.halo.msg3", "Hold Shift to unfold its authority");
        add("tooltip.entropy.halo.line1", "Effects:");
        add("tooltip.entropy.halo.line2", "You will never die");
        add("tooltip.entropy.halo.line3", "You will look down upon the world");
        add("tooltip.entropy.halo.line4", "You will become the ultimate");
        add("tooltip.entropy.halo.line5", "Death no longer limits you; each revival grants 60 seconds of invulnerability");
        add("tooltip.entropy.halo.line6", "Environmental damage no longer affects you; projectiles deal 90% less, the void deals 90% less");
        add("tooltip.entropy.halo.line7", "Nothing can deal a fatal blow to you");
        add("tooltip.entropy.halo.line8", "The world can no longer afflict you, starve you, or even move you");
        add("tooltip.entropy.halo.line9", "Your boons will be eternal, and you shall have the power of creative flight");
        add("tooltip.entropy.halo.line10", "Your judgment ignores all obstruction; under Annihilation every enemy within sixteen blocks vanishes, with a 60 second cooldown");
        add("tooltip.entropy.halo.line11", "Pluck any block from the world with your bare hands, in its original form");
        add("tooltip.entropy.halo.line12", "Extreme technology, extreme numbers");
        add("tooltip.entropy.halo.line13", "Yet merely a by-product of its operation");
        add("tooltip.entropy.items1", "Entropy: %s");
        add("tooltip.entropy.items2", "Count: %s");
        add("container.entropy.storage", "Entropy Storage");
    }
}
