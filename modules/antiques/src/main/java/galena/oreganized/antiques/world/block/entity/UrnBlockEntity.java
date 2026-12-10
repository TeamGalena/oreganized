package galena.oreganized.antiques.world.block.entity;

import galena.oreganized.antiques.index.AntiquesAttachmentTypes;
import galena.oreganized.antiques.index.AntiquesBlockEntities;
import galena.oreganized.antiques.index.AntiquesDataComponents;

import java.util.Optional;
import java.util.function.UnaryOperator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingExperienceDropEvent;

@EventBusSubscriber
public class UrnBlockEntity extends BlockEntity implements GameEventListener.Provider<UrnDeathListener> {

    private static final String TAG_KEY = "contents";

    private final UrnDeathListener listener = new UrnDeathListener(this);
    private UrnContents contents = UrnContents.EMPTY;
    private final WorldlyContainer container = new UrnContainer(this);

    public UrnBlockEntity(BlockPos pos, BlockState state) {
        super(AntiquesBlockEntities.URN.value(), pos, state);
    }

    @Override
    public UrnDeathListener getListener() {
        return listener;
    }

    public void dropContents() {
        if (!(getLevel() instanceof ServerLevel level)) return;

        var opening = getBlockPos().getBottomCenter().add(0, 1, 0);
        contents.items().forEach(item -> {
            var entity = new ItemEntity(level, opening.x(), opening.y(), opening.z(), item);
            level.addFreshEntity(entity);
        });

        ExperienceOrb.award(level, opening, contents.experience());

        contents = UrnContents.EMPTY;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        var ops = registries.createSerializationContext(NbtOps.INSTANCE);
        if (!contents.equals(UrnContents.EMPTY)) {
            tag.put(TAG_KEY, UrnContents.CODEC.encodeStart(ops, contents).getOrThrow());
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        var ops = registries.createSerializationContext(NbtOps.INSTANCE);

        if (tag.contains(TAG_KEY)) {
            UrnContents.CODEC.parse(ops, tag.get(TAG_KEY)).result().ifPresent(
                    decoded -> this.contents = decoded
            );
        }
    }

    @Override
    protected void applyImplicitComponents(DataComponentInput componentInput) {
        contents = componentInput.getOrDefault(AntiquesDataComponents.URN_CONTENTS.value(), UrnContents.EMPTY);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        components.set(AntiquesDataComponents.URN_CONTENTS.value(), contents);
    }

    private static Optional<UrnBlockEntity> consumedBy(LivingEntity entity) {
        var pos = entity.getData(AntiquesAttachmentTypes.CONSUMED_BY_URN);
        var level = entity.level();
        return pos.map(level::getBlockEntity)
                .filter(it -> it instanceof UrnBlockEntity)
                .map(it -> (UrnBlockEntity) it);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    private static void onExperienceDrops(LivingExperienceDropEvent event) {
        consumedBy(event.getEntity()).ifPresent(urn -> {
            urn.modifyContents(it -> it.withExperience(event.getDroppedExperience()));
            event.setCanceled(true);
        });
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    private static void onItemDrops(LivingDropsEvent event) {
        consumedBy(event.getEntity()).ifPresent(urn -> {
            urn.modifyContents(it -> it.withItems(
                    event.getDrops()
                            .stream()
                            .map(ItemEntity::getItem)
            ));
            event.setCanceled(true);
        });
    }

    public WorldlyContainer getContainer() {
        return container;
    }

    public UrnContents getContents() {
        return contents;
    }

    void modifyContents(UnaryOperator<UrnContents> operator) {
        this.contents = operator.apply(contents);
        setChanged();
    }

}
