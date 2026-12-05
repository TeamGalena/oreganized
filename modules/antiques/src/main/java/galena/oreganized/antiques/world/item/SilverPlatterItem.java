package galena.oreganized.antiques.world.item;

import galena.oreganized.antiques.index.AntiquesEntities;
import galena.oreganized.antiques.world.entity.SilverPlatterEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.gameevent.GameEvent;

public class SilverPlatterItem extends Item {

    public SilverPlatterItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var stack = context.getItemInHand();
        var level = context.getLevel();
        var player = context.getPlayer();
        var facing = context.getClickedFace();
        var pos = context.getClickedPos().relative(facing);

        if (facing == Direction.DOWN) {
            return InteractionResult.FAIL;
        }

        var entity = new SilverPlatterEntity(AntiquesEntities.SILVER_PLATTER.value(), level, pos, facing);

        if (entity.survives()) {
            if (!level.isClientSide()) {
                entity.playPlacementSound();
                level.gameEvent(player, GameEvent.ENTITY_PLACE, entity.position());
                level.addFreshEntity(entity);
            }

            stack.shrink(1);
            return InteractionResult.sidedSuccess(level.isClientSide());
        } else {
            return InteractionResult.CONSUME;
        }
    }
}
