package games.enchanted.verticalslabs.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class VerticalSlabBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock {
    public static final BooleanProperty SINGLE = BooleanProperty.create("single_slab");

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateManager) {
        stateManager.add(SINGLE);
        stateManager.add(BlockStateProperties.HORIZONTAL_FACING);
        stateManager.add(BlockStateProperties.WATERLOGGED);
    }

    public VerticalSlabBlock(BlockBehaviour.Properties settings) {
        super(settings);
        registerDefaultState(stateDefinition.any().trySetValue(SINGLE, true));
        registerDefaultState(stateDefinition.any().trySetValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH));
        registerDefaultState(stateDefinition.any().trySetValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Override
    public @NonNull VoxelShape getShape(BlockState state, @NonNull BlockGetter view, @NonNull BlockPos pos, @NonNull CollisionContext ctx) {
        if( !state.getValue(SINGLE) ) {
            return Shapes.block();
        }
        return switch ( state.getValue(FACING) ) {
            case Direction.NORTH -> Shapes.create(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.5f);
            case Direction.EAST -> Shapes.create(0.5f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
            case Direction.SOUTH -> Shapes.create(0.0f, 0.0f, 0.5f, 1.0f, 1.0f, 1.0f);
            case Direction.WEST -> Shapes.create(0.0f, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            default -> Shapes.block();
        };
    }

    @Override
    public boolean useShapeForLightOcclusion(@NonNull BlockState state) {
        return true;
    }

    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        ItemStack itemStack = context.getItemInHand();
        if ( !state.getValue(SINGLE) || !(itemStack.is(this.asItem())) ) {
            return false;
        }
        if ( !context.replacingClickedOnBlock() ) {
            return true;
        }

        double hitposX = context.getClickLocation().x - (double)context.getClickedPos().getX();
        double hitposZ = context.getClickLocation().z - (double)context.getClickedPos().getZ();

        Direction facingDirection = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
        return switch (facingDirection) {
            case Direction.NORTH -> hitposZ >= 0.5;
            case Direction.EAST -> hitposX <= 0.5;
            case Direction.SOUTH -> hitposZ <= 0.5;
            case Direction.WEST -> hitposX >= 0.5;
            default -> false;
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockPos blockPos = ctx.getClickedPos();
        BlockState replacingBlockState = ctx.getLevel().getBlockState(blockPos);
        FluidState replacingFluidState = ctx.getLevel().getFluidState(blockPos);

        // if replacing a vertical slab, turn existing slab into double slab
        if (replacingBlockState.is(this)) {
            return replacingBlockState
                .setValue(SINGLE, false)
                .setValue(BlockStateProperties.WATERLOGGED, false);
        }
        
        // normal placement logic
        return this.defaultBlockState()
            .setValue(BlockStateProperties.HORIZONTAL_FACING, ctx.getHorizontalDirection())
            .setValue(BlockStateProperties.WATERLOGGED, replacingFluidState.getType() == Fluids.WATER);
    }

    @Override
    public @NonNull FluidState getFluidState(BlockState state) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            return Fluids.WATER.getSource();
        }
        return state.getFluidState();
    }
    
    @Override
    public boolean placeLiquid(@NonNull LevelAccessor world, @NonNull BlockPos pos, BlockState state, @NonNull FluidState fluidState) {
        if (state.getValue(SINGLE)) {
            return SimpleWaterloggedBlock.super.placeLiquid(world, pos, state, fluidState);
        }
        return false;
    }

    @Override
    public boolean canPlaceLiquid(@Nullable LivingEntity user, @NonNull BlockGetter level, @NonNull BlockPos pos, BlockState state, @NonNull FluidState fluidState) {
        if (state.getValue(SINGLE)) {
            return SimpleWaterloggedBlock.super.canPlaceLiquid(user, level, pos, state, fluidState);
        }
        return false;
    }

    @Override
    protected @NonNull BlockState updateShape(BlockState blockState, @NonNull LevelReader levelReader, @NonNull ScheduledTickAccess scheduledTickAccess, @NonNull BlockPos pos, @NonNull Direction direction, @NonNull BlockPos pos2, @NonNull BlockState blockState2, @NonNull RandomSource randomSource) {
        if (blockState.getValue(BlockStateProperties.WATERLOGGED)) {
            scheduledTickAccess.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(levelReader));
        }
        return super.updateShape(blockState, levelReader, scheduledTickAccess, pos, direction, pos2, blockState2, randomSource);
    }
    
    @Override
    protected boolean isPathfindable(BlockState state, @NonNull PathComputationType type) {
        return !state.getValue(SINGLE);
    }
}
