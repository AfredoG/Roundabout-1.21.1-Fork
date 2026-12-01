package net.hydra.jojomod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GinkgoFallenLeavesBlock extends BushBlock {
    public static final com.mojang.serialization.MapCodec<GinkgoFallenLeavesBlock> CODEC = simpleCodec(GinkgoFallenLeavesBlock::new);
    @Override public com.mojang.serialization.MapCodec<GinkgoFallenLeavesBlock> codec() { return CODEC; }

    private static final VoxelShape SHAPE =
            Block.box(0, 0, 0, 16, 1, 16);

    public GinkgoFallenLeavesBlock(Properties properties) {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level,
                               BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}