package galena.oreganized.antiques.world.block.entity;

import galena.oreganized.antiques.index.AntiquesAttachmentTypes;
import galena.oreganized.antiques.index.AntiquesTags;
import galena.oreganized.antiques.world.block.UrnBlock;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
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
        if (!be.getBlockState().getValue(BlockStateProperties.OPEN)) return false;

        var entity = context.sourceEntity();
        if (!(entity instanceof LivingEntity)) return false;
        if (entity.getType().is(AntiquesTags.Entities.URN_BLACKLIST)) return false;

        if (entity.getData(AntiquesAttachmentTypes.CONSUMED_BY_URN).isPresent()) return false;

        UrnBlock.seal(level, be.getBlockPos(), be.getBlockState());

        entity.setData(AntiquesAttachmentTypes.CONSUMED_BY_URN, Optional.of(be.getBlockPos()));

        return true;
    }
}
