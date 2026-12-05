package com.xlnz.entropy.block;

import com.xlnz.entropy.Entropy;
import com.xlnz.entropy.block.custom.EntropyDissolverBlock;
import com.xlnz.entropy.block.custom.EntropyGeneratorBlock;
import com.xlnz.entropy.block.custom.EntropyStorageBlock;
import com.xlnz.entropy.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.BiFunction;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Entropy.MOD_ID);
    
    public static final DeferredBlock<Block> ENTROPY_BLOCK = registerBlocks("entropy_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.5F).requiresCorrectToolForDrops()));
    
    public static final DeferredBlock<EntropyGeneratorBlock> ENTROPY_GENERATOR = registerBlocks("entropy_generator",
            () -> new EntropyGeneratorBlock(BlockBehaviour.Properties.of().strength(1.5F).requiresCorrectToolForDrops()));
    
    public static final DeferredBlock<EntropyStorageBlock> ENTROPY_STORAGE = registerBlocks("entropy_storage",
            () -> new EntropyStorageBlock(BlockBehaviour.Properties.of().strength(1.5F).requiresCorrectToolForDrops()),
            BlockItem::new,
            new Item.Properties().stacksTo(1));

    public static final DeferredBlock<EntropyDissolverBlock> ENTROPY_DISSOLVER = registerBlocks("entropy_dissolver",
            () -> new EntropyDissolverBlock(BlockBehaviour.Properties.of().strength(1.5F).requiresCorrectToolForDrops()));
    
    
    private static <T extends Block> DeferredBlock<T> registerBlocks(String name, Supplier<T> block) {
        return registerBlocks(name, block, BlockItem::new);
    }

    private static <T extends Block> DeferredBlock<T> registerBlocks(String name, Supplier<T> block,
                                                                     BiFunction<Block, Item.Properties, ? extends BlockItem> itemFactory) {
        return registerBlocks(name, block, itemFactory, new Item.Properties());
    }
    
    private static <T extends Block> DeferredBlock<T> registerBlocks(String name, Supplier<T> block,
                                                                     BiFunction<Block, Item.Properties, ? extends BlockItem> itemFactory,
                                                                     Item.Properties itemProperties) {
        DeferredBlock<T> blocks = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> itemFactory.apply(blocks.get(), itemProperties));
        return blocks;
    }
    
    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
