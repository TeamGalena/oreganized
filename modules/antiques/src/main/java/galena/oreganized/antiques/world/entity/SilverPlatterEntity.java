package galena.oreganized.antiques.world.entity;

import galena.oreganized.antiques.index.AntiquesItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SilverPlatterEntity extends ItemFrame {

    public SilverPlatterEntity(EntityType<? extends ItemFrame> entityType, Level level) {
        super(entityType, level);
        setDirection(Direction.UP);
    }

    public SilverPlatterEntity(EntityType<? extends ItemFrame> entityType, Level level, BlockPos pos) {
        super(entityType, level);
        this.pos = pos;
        setDirection(Direction.UP);
    }

    @Override
    public ItemStack getFrameItemStack() {
        return AntiquesItems.SILVER_PLATTER.toStack();
    }
}
