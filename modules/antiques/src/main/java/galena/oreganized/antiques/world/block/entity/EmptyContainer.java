package galena.oreganized.antiques.world.block.entity;

import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;

public class EmptyContainer extends SimpleContainer implements WorldlyContainer {

    public static final EmptyContainer INSTANCE = new EmptyContainer();

    private EmptyContainer() {
        super(0);
    }

    public int[] getSlotsForFace(Direction side) {
        return new int[0];
    }

    public boolean canPlaceItemThroughFace(int index, ItemStack itemStack, @Nullable Direction direction) {
        return false;
    }

    public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
        return false;
    }
}
