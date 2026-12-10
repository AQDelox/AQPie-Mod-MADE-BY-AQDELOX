/*package com.aq.jaqmod.block;

import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class AQBlock {

    public static Block register (BlockItem id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {

        Block block = register(id.block(), blockFactory, properties);

        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));

        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    

    

    

}
*/