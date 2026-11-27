package com.example;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block DUPLICATING_BLOCK = Registry.register(
            Regis-tries.BLOCK,
            Identifier.of("example", "duplicating_block"),
            new Block(AbstractBlock.Settings.copy(Blocks.STONE));
    }
}
