package com.example;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;

public class DuplicatingBlockEntity extends BlockEntity {
    public DuplicatingBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DUPLICATING_BLOCK_ENTITY, pos, state);
    }
}
