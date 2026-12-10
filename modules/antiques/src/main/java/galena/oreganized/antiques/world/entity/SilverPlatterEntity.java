package galena.oreganized.antiques.world.entity;

import galena.oreganized.antiques.index.AntiquesItems;
import galena.oreganized.argentum.index.ArgentumSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SilverPlatterEntity extends ItemFrame {

    public SilverPlatterEntity(EntityType<? extends ItemFrame> entityType, Level level) {
        super(entityType, level);
    }

    public SilverPlatterEntity(EntityType<? extends ItemFrame> entityType, Level level, BlockPos pos, Direction facing) {
        super(entityType, level);
        this.pos = pos;
        setDirection(facing);
    }

    @Override
    public ItemStack getFrameItemStack() {
        return AntiquesItems.SILVER_PLATTER.toStack();
    }

    @Override
    public SoundEvent getPlaceSound() {
        return ArgentumSounds.SILVER.getPlaceSound();
    }

    @Override
    public SoundEvent getBreakSound() {
        return ArgentumSounds.SILVER.getBreakSound();
    }
}
