package com.xlnz.entropy.entropy.storage;

import com.xlnz.entropy.item.upgrade.StorageUpgradeItem;

import net.minecraft.world.item.ItemStack;

/**
 * 存储方块的"数值与槽位规则"唯一来源
 * 界面、方块实体、升级物品注册都从这里取数
 */
public final class StorageUpgradeRules {

    /** 容量升级的最高等级 */
    public static final int MAX_CAPACITY_TIER = 5;

    /** 槽位扩展的最高等级 */
    public static final int MAX_SLOT_TIER = 5;

    /** 升级槽 0：容量升级。 */
    public static final int SLOT_CAPACITY = 0;

    /** 升级槽 1：槽位扩展升级。 */
    public static final int SLOT_EXPANSION = 1;

    private StorageUpgradeRules() {}

    public static int getCapacity(int tier) {
        if (tier < 0 || tier > MAX_CAPACITY_TIER) {
            throw new IllegalArgumentException("Invalid capacity tier: " + tier);
        }
        int capacity = 128;
        for (int i = 0; i < tier; i++) {
            if (i < 2) {
                capacity = Math.multiplyExact(capacity, 8);
            } else if (i == 4) {
                capacity = 2147483647;
            } else {
                capacity = Math.multiplyExact(capacity, 64);
            }
        }
        return capacity;
    }

    public static int getSlotCount(int tier) {
        if (tier < 0 || tier > MAX_SLOT_TIER) {
            throw new IllegalArgumentException("Invalid slot tier: " + tier);
        }
        return 9 * (tier + 1);
    }

    /**
     * 这件物品能不能放进这个升级槽（只看"物品类型和槽位是否匹配"）。
     * 空栈返回 false。
     */
    public static boolean isValidUpgradeItem(int upgradeSlot, ItemStack stack) {
        if (stack.isEmpty() || !(stack.getItem() instanceof StorageUpgradeItem upgrade)) {
            return false;
        }

        return switch (upgradeSlot) {
            case SLOT_CAPACITY -> upgrade.getUpgradeType() == StorageUpgradeItem.UpgradeType.CAPACITY;
            case SLOT_EXPANSION -> upgrade.getUpgradeType() == StorageUpgradeItem.UpgradeType.SLOT_EXPANSION;
            default -> false;
        };
    }
}
