package com.xlnz.entropy.block.entites;

import com.xlnz.entropy.block.ModBlockEntities;
import com.xlnz.entropy.entropy.storage.StorageInventory;
import com.xlnz.entropy.entropy.storage.StorageUpgradeRules;
import com.xlnz.entropy.item.upgrade.StorageUpgradeItem;
import com.xlnz.entropy.menu.EntropyStorageMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;

public class EntropyStorageBlockEntity extends BlockEntity implements MenuProvider, IItemHandler {

    private final StorageInventory inventory = new StorageInventory();
    private final SimpleContainer upgradeInventory;
    // 保存上一次成功应用的升级物品
    private ItemStack appliedCapacityUpgrade = ItemStack.EMPTY;
    private ItemStack appliedSlotUpgrade = ItemStack.EMPTY;

    public EntropyStorageBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.ENTROPY_STORAGE.get(), pos, blockState);
        this.upgradeInventory = new SimpleContainer(2) {
            @Override
            public void setChanged() {
                super.setChanged();
                EntropyStorageBlockEntity.this.setChanged();
            }
        };
        inventory.setOnChanged(this::setChanged);
    }

    public StorageInventory getInventory() {
        return inventory;
    }

    public SimpleContainer getUpgradeInventory() {
        return upgradeInventory;
    }

    public boolean isValidUpgrade(int slot, ItemStack stack) {
        // 空槽是合法状态：玩家必须能把槽里的升级取走（getUpgradeTier 也靠这条把空槽当等级 0）
        if (stack.isEmpty()) {
            return true;
        }

        return StorageUpgradeRules.isValidUpgradeItem(slot, stack);
    }

    /**
     * 根据升级槽中的物品获取目标等级。
     * 空槽代表等级 0。
     * 无效物品返回 -1。
     */
    private int getUpgradeTier(int slot, ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        if (!(stack.getItem() instanceof StorageUpgradeItem upgrade) || !isValidUpgrade(slot, stack)) {
            return -1;
        }
        return upgrade.getTier();
    }

    /**
     * 应用两个升级槽中的升级。
     */
    public boolean applyUpgradeChange() {
        ItemStack capacityStack = upgradeInventory.getItem(0).copy();
        ItemStack slotStack = upgradeInventory.getItem(1).copy();

        int targetCapacityTier = getUpgradeTier(0, capacityStack);
        int targetSlotTier = getUpgradeTier(1, slotStack);

        if (targetCapacityTier < 0 || targetSlotTier < 0) {
            restoreUpgradeInventory();
            return false;
        }

        int oldCapacityTier = inventory.getCapacityTier();
        int oldSlotTier = inventory.getSlotTier();

        boolean slotChanged = false;

        // 先修改槽位等级
        if (targetSlotTier != oldSlotTier) {
            if (!inventory.setSlotTier(targetSlotTier)) {
                restoreUpgradeInventory();
                return false;
            }

            slotChanged = true;
        }

        // 再修改容量等级
        if (targetCapacityTier != oldCapacityTier) {
            if (!inventory.setCapacityTier(targetCapacityTier)) {
                if (slotChanged) {
                    inventory.setSlotTier(oldSlotTier);
                }

                restoreUpgradeInventory();
                return false;
            }
        }

        // 两种升级都成功，更新快照
        appliedCapacityUpgrade = capacityStack.copy();
        appliedSlotUpgrade = slotStack.copy();

        return true;
    }

    /**
     * 恢复上一次成功应用的升级物品。
     */
    private void restoreUpgradeInventory() {
        upgradeInventory.setItem(0, appliedCapacityUpgrade.copy());
        upgradeInventory.setItem(1, appliedSlotUpgrade.copy());
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.entropy.storage");
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new EntropyStorageMenu(containerId, playerInventory, ContainerLevelAccess.create(level, worldPosition), worldPosition, inventory.getSlotTier(), this);
    }

    // ===== IItemHandler =====
    // 这是我们对外暴露的唯一物品接口：漏斗（NeoForge 的 VanillaInventoryCodeHooks 会先查这个能力）、
    // AE2、管道都走这里；比较器不再依赖 Container，而是由方块自己算（见 EntropyStorageBlock）。

    @Override
    public int getSlots() {
        return inventory.getSlotCount();
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return inventory.extractItem(slot, Integer.MAX_VALUE, true);
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        return inventory.insertItem(slot, stack, simulate);
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        return inventory.extractItem(slot, amount, simulate);
    }

    @Override
    public int getSlotLimit(int slot) {
        // 每格上限 = 容量档对应的数值（容量本身已经是 int，不会再溢出）
        return inventory.getCapacity();
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }

        // 只问不拿：能收下一部分，才算"这一格可以放这个物品"
        ItemStack remainder = inventory.insertItem(slot, stack, true);
        return remainder.getCount() < stack.getCount();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        tag.put("inventory", inventory.save(provider));
        ItemStack capacityUpgrade = upgradeInventory.getItem(0);
        ItemStack slotUpgrade = upgradeInventory.getItem(1);
        if (!capacityUpgrade.isEmpty()) {
            tag.put("capacityUpgrade", capacityUpgrade.save(provider));
        }
        if (!slotUpgrade.isEmpty()) {
            tag.put("slotUpgrade", slotUpgrade.save(provider));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        inventory.load(tag.getCompound("inventory"), provider);
        upgradeInventory.setItem(0, ItemStack.parseOptional(provider, tag.getCompound("capacityUpgrade")));
        upgradeInventory.setItem(1, ItemStack.parseOptional(provider, tag.getCompound("slotUpgrade")));
        for (int i = 0; i < 2; i++) {
            ItemStack stack = upgradeInventory.getItem(i);
            if (!stack.isEmpty()) {
                if (!isValidUpgrade(i, stack)) {
                    upgradeInventory.setItem(i, ItemStack.EMPTY);
                } else {
                    stack.setCount(1);
                }
            }
        }

        // 记录当前升级物品，作为之后判断升级变化的基准
        appliedCapacityUpgrade = upgradeInventory.getItem(0).copy();
        appliedSlotUpgrade = upgradeInventory.getItem(1).copy();
    }
}
