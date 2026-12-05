package galena.oreganized.argentum.world.item;

import galena.oreganized.OConstants;
import galena.oreganized.argentum.index.ArgentumItems;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(Dist.CLIENT)
public class MoondialItem {

    public static final ResourceLocation MOON_PHASE = OConstants.modLoc("moon_phase");

    public static final int FRAMES = 8;

    public static final String TOOLTIP_KEY = OConstants.modLoc("day").toLanguageKey("tooltip");

    private static final int TICKS_PER_DAY = 24000;

    @SubscribeEvent
    private static void addTooltip(ItemTooltipEvent event) {
        if (event.getItemStack().is(ArgentumItems.MOONDIAL)) {
            var user = event.getEntity();
            if (user == null) return;
            var level = event.getEntity().level();
            var day = level.getGameTime() / TICKS_PER_DAY;
            event.getToolTip().add(Component.translatable(TOOLTIP_KEY, day));
        }
    }

}
