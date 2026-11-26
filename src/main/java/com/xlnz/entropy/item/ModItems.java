package com.xlnz.entropy.item;

import com.xlnz.entropy.Entropy;
import com.xlnz.entropy.item.custom.HaloItem;
import com.xlnz.entropy.item.upgrade.StorageUpgradeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Entropy.MOD_ID);
    
    public static final DeferredItem<Item> ENTROPY = ITEMS.register("entropy",
            () -> new ModItem(new Item.Properties(), "跨越那万千岁月，直至最后的终点", 0xFF0000));

    public static final DeferredItem<Item> HALO = ITEMS.register("halo",
            () -> new HaloItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));
    
    public static final DeferredItem<StorageUpgradeItem> STORAGE_CAPACITY_UPGRADE_1 = ITEMS.register("upgrade/storage_capacity_upgrade_1",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.CAPACITY, 1));

    public static final DeferredItem<StorageUpgradeItem> STORAGE_CAPACITY_UPGRADE_2 = ITEMS.register("upgrade/storage_capacity_upgrade_2",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.CAPACITY, 2));
    
    public static final DeferredItem<StorageUpgradeItem> STORAGE_CAPACITY_UPGRADE_3 = ITEMS.register("upgrade/storage_capacity_upgrade_3",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.CAPACITY, 3));

    public static final DeferredItem<StorageUpgradeItem> STORAGE_CAPACITY_UPGRADE_4 = ITEMS.register("upgrade/storage_capacity_upgrade_4",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.CAPACITY, 4));

    public static final DeferredItem<StorageUpgradeItem> STORAGE_CAPACITY_UPGRADE_5 = ITEMS.register("upgrade/storage_capacity_upgrade_5",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.CAPACITY, 5));
    
    public static final DeferredItem<StorageUpgradeItem> STORAGE_SLOT_UPGRADE_1 = ITEMS.register("upgrade/storage_slot_upgrade_1",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.SLOT_EXPANSION, 1));

    public static final DeferredItem<StorageUpgradeItem> STORAGE_SLOT_UPGRADE_2 = ITEMS.register("upgrade/storage_slot_upgrade_2",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.SLOT_EXPANSION, 2));
    
    public static final DeferredItem<StorageUpgradeItem> STORAGE_SLOT_UPGRADE_3 = ITEMS.register("upgrade/storage_slot_upgrade_3",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.SLOT_EXPANSION, 3));

    public static final DeferredItem<StorageUpgradeItem> STORAGE_SLOT_UPGRADE_4 = ITEMS.register("upgrade/storage_slot_upgrade_4",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.SLOT_EXPANSION, 4));

    public static final DeferredItem<StorageUpgradeItem> STORAGE_SLOT_UPGRADE_5 = ITEMS.register("upgrade/storage_slot_upgrade_5",
            () -> new StorageUpgradeItem(new Item.Properties(), StorageUpgradeItem.UpgradeType.SLOT_EXPANSION, 5));
    
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
