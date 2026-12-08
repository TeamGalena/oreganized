package galena.oreganized.antiques.world.block;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.OPEN;

import galena.oreganized.antiques.index.AntiquesDataComponents;
import galena.oreganized.antiques.world.block.entity.UrnBlockEntity;
import galena.oreganized.antiques.world.block.entity.UrnContents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;

public class UrnBlock extends Block implements EntityBlock {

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
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(OPEN)) {
            return InteractionResult.PASS;
        }

        var be = level.getBlockEntity(pos);
        if (!(be instanceof UrnBlockEntity urn)) return InteractionResult.FAIL;

        level.setBlockAndUpdate(pos, state.setValue(OPEN, true));
        urn.dropContents();

        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var stack = context.getItemInHand();
        var contents = stack.getOrDefault(AntiquesDataComponents.URN_CONTENTS, UrnContents.EMPTY);
        return defaultBlockState().setValue(OPEN, contents.equals(UrnContents.EMPTY));
    }
}
