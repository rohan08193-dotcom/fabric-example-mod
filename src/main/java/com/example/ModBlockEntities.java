package com.example;

import net.fabricmc.fabricapi.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static final BlockEntityType<DuplicatingBlockEntity> DUPLICATING_BLOCK_ENTITY = Registry.register(
            Regis-tries.BLOCK_ENTITY_TYPE,
            Identifier.of("example", "duplicating_block_entity"),
            FabricBlockEntityTypeBuilder.create(DuplicatingBlockEntity::new, ModBlocks.DUPLICATING_BLOCK).build();
    }
}
