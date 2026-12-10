package galena.oreganized.antiques.world.block;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.OPEN;

import galena.oreganized.antiques.index.AntiquesDataComponents;
import galena.oreganized.antiques.index.AntiquesSounds;
import galena.oreganized.antiques.world.block.entity.EmptyContainer;
import galena.oreganized.antiques.world.block.entity.UrnBlockEntity;
import galena.oreganized.antiques.world.block.entity.UrnContents;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.WorldlyContainerHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class UrnBlock extends Block implements EntityBlock, WorldlyContainerHolder {

    private static final VoxelShape OPEN_SHAPE = Shapes.or(
            Block.box(1.0F, 6.0F, 1.0F, 15.0F, 14.0F, 15.0F),
            Block.box(5.0F, 0.0F, 5.0F, 11.0F, 6.0F, 11.0F)
    );

    private static final VoxelShape CLOSED_SHAPE = Shapes.or(
            OPEN_SHAPE,
            Block.box(4.0F, 14.0F, 4.0F, 12.0F, 16.0F, 12.0F)
    );

    public UrnBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(OPEN, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(OPEN);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new UrnBlockEntity(pos, state);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        var open = state.getValue(OPEN);
        return open ? OPEN_SHAPE : CLOSED_SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(OPEN)) {
            return InteractionResult.PASS;
        }

        var be = level.getBlockEntity(pos);
        if (!(be instanceof UrnBlockEntity urn)) return InteractionResult.FAIL;

        open(level, pos, state);
        urn.dropContents();

        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    public static void seal(Level level, BlockPos pos, BlockState state) {
        level.setBlockAndUpdate(pos, state.setValue(OPEN, false));
        level.playSound(null, pos, AntiquesSounds.URN.getPlaceSound(), SoundSource.BLOCKS, 1F, 0.5F);
    }

    public static void open(Level level, BlockPos pos, BlockState state) {
        level.setBlockAndUpdate(pos, state.setValue(OPEN, true));
        level.playSound(null, pos, AntiquesSounds.URN.getPlaceSound(), SoundSource.BLOCKS, 1F, 0.5F);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var stack = context.getItemInHand();
        var contents = stack.getOrDefault(AntiquesDataComponents.URN_CONTENTS, UrnContents.EMPTY);
        return defaultBlockState().setValue(OPEN, contents.equals(UrnContents.EMPTY));
    }

    @Override
    public WorldlyContainer getContainer(BlockState state, LevelAccessor level, BlockPos pos) {
        var be = level.getBlockEntity(pos);
        if (be instanceof UrnBlockEntity urn) return urn.getContainer();
        return EmptyContainer.INSTANCE;
    }
}
