package galena.oreganized.antiques.client.render.entity;

import galena.oreganized.antiques.index.AntiquesEntities;
import galena.oreganized.antiques.world.entity.SilverPlatterEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(Dist.CLIENT)
public class SilverPlatterRender extends ItemFrameRenderer<SilverPlatterEntity> {

    private static final ModelResourceLocation MODEL_LOCATION = new ModelResourceLocation(AntiquesEntities.SILVER_PLATTER.getId().withPrefix("block/"), "standalone");

    public SilverPlatterRender(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ModelResourceLocation getFrameModelResourceLoc(SilverPlatterEntity entity, ItemStack item) {
        return MODEL_LOCATION;
    }

    @SubscribeEvent
    private static void registerModel(ModelEvent.RegisterAdditional event) {
        event.register(MODEL_LOCATION);
    }

}
