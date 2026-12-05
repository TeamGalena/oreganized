package galena.oreganized.argentum.client;

import galena.oreganized.argentum.index.ArgentumDataComponents;
import galena.oreganized.argentum.index.ArgentumItems;
import galena.oreganized.argentum.world.item.MoondialItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(Dist.CLIENT)
public class ArgentumClient {

    @SubscribeEvent
    private static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(ArgentumClient::registerItemProperties);
    }

    private static void registerItemProperties() {
        ItemProperties.register(ArgentumItems.SILVER_MIRROR.get(), ArgentumDataComponents.MIRROR_LEVEL.getId(), (stack, level, entity, seed) ->
                stack.getOrDefault(ArgentumDataComponents.MIRROR_LEVEL.get(), 8)
        );

        ItemProperties.register(ArgentumItems.MOONDIAL.get(), MoondialItem.MOON_PHASE, (stack, level, entity, seed) ->
                level == null ? 0 : level.getMoonPhase()
        );
    }

}
