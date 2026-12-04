package galena.oreganized.antiques.index;

import com.teamabnormals.blueprint.core.util.registry.EntitySubRegistryHelper;
import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.antiques.client.render.entity.SilverPlatterRender;
import galena.oreganized.antiques.world.entity.SilverPlatterEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(AntiquesModule.MOD_ID)
@EventBusSubscriber(Dist.CLIENT)
public class AntiquesEntities {

    private static final EntitySubRegistryHelper ENTITIES = AntiquesModule.REGISTRY_HELPER.getEntitySubHelper();

    public static final DeferredHolder<EntityType<?>, EntityType<SilverPlatterEntity>> SILVER_PLATTER = ENTITIES.createEntity(
            "silver_platter",
            SilverPlatterEntity::new,
            MobCategory.MISC,
            0.8F, 0.4F
    );

    @SubscribeEvent
    private static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(SILVER_PLATTER.value(), SilverPlatterRender::new);
    }

}
