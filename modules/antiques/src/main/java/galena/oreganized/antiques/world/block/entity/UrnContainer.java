package galena.oreganized.antiques.world.block.entity;

import galena.oreganized.antiques.world.block.UrnBlock;

import java.util.Optional;
import java.util.stream.Stream;

import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.Nullable;

public class UrnContainer implements WorldlyContainer {

    private final UrnBlockEntity be;

    public UrnContainer(UrnBlockEntity be) {
        this.be = be;
    }

    @Override
    public int[] getSlotsForFace(Direction direction) {
        if (direction == Direction.DOWN) return new int[]{0};
        return new int[0];
    }

    @Override
    public boolean canPlaceItemThroughFace(int i, ItemStack itemStack, @Nullable Direction direction) {
        return false;
    }

    @Override
    public boolean canTakeItemThroughFace(int i, ItemStack itemStack, Direction direction) {
        return direction == Direction.DOWN;
    }

    @Override
    public int getContainerSize() {
        return be.getContents().items().size();
    }

    @Override
    public boolean isEmpty() {
        return be.getContents().items().isEmpty();
    }

    @Override
    public ItemStack getItem(int slot) {
        var stacks = be.getContents().items();
        if (slot >= stacks.size()) return ItemStack.EMPTY;
        return Optional.ofNullable(stacks.get(slot)).orElse(ItemStack.EMPTY);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        var stacks = be.getContents().items().stream()
                .map(ItemStack::copy)
                .toList();

        if (slot >= stacks.size()) return ItemStack.EMPTY;

        var removed = ContainerHelper.removeItem(stacks, slot, amount);
        be.modifyContents(it -> it.withItems(stacks.stream()));
        if (isEmpty() && be.hasLevel()) {
            be.modifyContents($ -> UrnContents.EMPTY);
            UrnBlock.open(be.getLevel(), be.getBlockPos(), be.getBlockState());
        }
        return removed;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return removeItem(slot, 64);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        // not supported
    }

    @Override
    public void setChanged() {

    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(be, player) &&
                !be.getBlockState().getValue(BlockStateProperties.OPEN);
    }

    @Override
    public void clearContent() {
        be.modifyContents(it -> it.withItems(Stream.empty()));
    }
}
