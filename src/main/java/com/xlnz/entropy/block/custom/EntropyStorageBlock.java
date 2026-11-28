package com.xlnz.entropy.block.custom;

import com.mojang.serialization.MapCodec;
import com.xlnz.entropy.block.entites.EntropyStorageBlockEntity;
import com.xlnz.entropy.entropy.storage.StorageInventory;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class EntropyStorageBlock extends BaseEntityBlock {
    
    public static final MapCodec<EntropyStorageBlock> CODEC = simpleCodec(EntropyStorageBlock::new);
    
    public EntropyStorageBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new EntropyStorageBlockEntity(pos, state);
    }
    
    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }
    
    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        ItemStack stack = new ItemStack(this);
        BlockEntity blockEntity = builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (blockEntity instanceof EntropyStorageBlockEntity storage) {
            storage.saveToItem(stack, builder.getLevel().registryAccess());
        }
        return List.of(stack);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            BlockEntity blockEntity = level.getBlockEntity(pos);

            if (blockEntity instanceof EntropyStorageBlockEntity storage) {
                serverPlayer.openMenu(storage, buf -> {
                    buf.writeBlockPos(pos);
                    buf.writeInt(storage.getInventory().getSlotTier());
                });
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    // ===== 比较器读数 =====
    // 原版的做法（AbstractContainerMenu#getRedstoneSignalFromContainer：758-774）是
    // "每格 数量 / 该物品最大堆叠（64），求平均，再映射到 0-15"。
    // 我们的每格能装到 33,554,432，用 64 当分母会让"9 格各 64 个"直接读到 15，
    // 所以改成分母 = 该格容量，读数就变成"装满了多少比例"，与容量档无关。
    //
    // 注意：方块实体每次改库存都会调 setChanged()，而父类 BlockEntity#setChanged 里
    // 已经做了 level.updateNeighbourForOutputSignal（BlockEntity.java:191-202），
    // 所以比较器会在同一 tick 被唤醒并调用下面这个方法，不需要额外的通知代码。

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (!(blockEntity instanceof EntropyStorageBlockEntity storage)) {
            return 0;
        }

        StorageInventory inventory = storage.getInventory();
        int slots = inventory.getSlotCount();
        if (slots <= 0) {
            return 0;
        }

        int capacity = inventory.getCapacity();
        if (capacity <= 0) {
            return 0;
        }

        float fill = 0.0F;
        for (int i = 0; i < slots; i++) {
            // 只读数量，不复制 ItemStack
            int amount = inventory.getAmount(i);
            if (amount > 0) {
                fill += (float) amount / (float) capacity;
            }
        }
        fill /= (float) slots;

        // 原版 Mth.lerpDiscrete(f, 0, 15) = floor(f * 14) + (f > 0 ? 1 : 0)，
        // 也就是"有任何东西时至少为 1"；clamp 只是防御，正常情况下 fill 不会超过 1。
        return Mth.clamp(Mth.lerpDiscrete(fill, 0, 15), 0, 15);
    }
}
