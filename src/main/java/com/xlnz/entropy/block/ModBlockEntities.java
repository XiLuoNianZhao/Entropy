package com.xlnz.entropy.block;

import com.xlnz.entropy.Entropy;
import com.xlnz.entropy.block.entites.EntropyDissolverBlockEntity;
import com.xlnz.entropy.block.entites.EntropyGeneratorBlockEntity;
import com.xlnz.entropy.block.entites.EntropyStorageBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {
    
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Entropy.MOD_ID);
    
    
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EntropyGeneratorBlockEntity>> ENTROPY_GENERATOR =
            BLOCK_ENTITIES.register("entropy_generator",
                    () -> BlockEntityType.Builder.of(EntropyGeneratorBlockEntity::new, ModBlocks.ENTROPY_GENERATOR.get()).build(null));
    
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EntropyStorageBlockEntity>> ENTROPY_STORAGE = 
            BLOCK_ENTITIES.register("entropy_storage",
                    () -> BlockEntityType.Builder.of(EntropyStorageBlockEntity::new, ModBlocks.ENTROPY_STORAGE.get()).build(null));
    
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EntropyDissolverBlockEntity>> ENTROPY_DISSOLVER =
            BLOCK_ENTITIES.register("entropy_dissolver",
                    () -> BlockEntityType.Builder.of(EntropyDissolverBlockEntity::new, ModBlocks.ENTROPY_DISSOLVER.get()).build(null));
    
    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
