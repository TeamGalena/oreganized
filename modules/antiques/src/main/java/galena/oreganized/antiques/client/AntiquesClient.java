package galena.oreganized.antiques.client;

import galena.oreganized.antiques.index.AntiquesBlocks;
import galena.oreganized.antiques.index.AntiquesDataComponents;
import galena.oreganized.antiques.world.block.entity.UrnContents;
import galena.oreganized.antiques.world.item.UrnItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(Dist.CLIENT)
public class AntiquesClient {

    @SubscribeEvent
    private static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(AntiquesClient::registerItemProperties);
    }

    private static void registerItemProperties() {
        ItemProperties.register(
                AntiquesBlocks.URN.value().asItem(),
                UrnItem.CLOSED_KEY,
                (stack, level, entity, seed) -> {
                    var contents = stack.getOrDefault(AntiquesDataComponents.URN_CONTENTS, UrnContents.EMPTY);
                    return contents.equals(UrnContents.EMPTY) ? 0 : 1;
                }
        );
    }

}
