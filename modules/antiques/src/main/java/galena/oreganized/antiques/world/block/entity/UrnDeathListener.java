package galena.oreganized.antiques.world.block.entity;

import galena.oreganized.antiques.index.AntiquesAttachmentTypes;

import java.util.Optional;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.gameevent.BlockPositionSource;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.world.phys.Vec3;

public class UrnDeathListener implements GameEventListener {

    private final PositionSource listenerSource;
    private final UrnBlockEntity be;

    public UrnDeathListener(UrnBlockEntity be) {
        this.be = be;
        this.listenerSource = new BlockPositionSource(be.getBlockPos());
    }

    @Override
    public PositionSource getListenerSource() {
        return listenerSource;
    }

    @Override
    public int getListenerRadius() {
        return 5;
    }

    @Override
    public boolean handleGameEvent(ServerLevel level, Holder<GameEvent> event, GameEvent.Context context, Vec3 pos) {
        if (!GameEvent.ENTITY_DIE.is(event)) return false;
        var entity = context.sourceEntity();
        if (!(entity instanceof ServerPlayer player)) return false;
        if (!be.getBlockState().getValue(BlockStateProperties.OPEN)) return false;

        level.setBlockAndUpdate(be.getBlockPos(), be.getBlockState().setValue(BlockStateProperties.OPEN, false));

        player.setData(AntiquesAttachmentTypes.CONSUMED_BY_URN, Optional.of(be.getBlockPos()));

        return true;
    }
}
