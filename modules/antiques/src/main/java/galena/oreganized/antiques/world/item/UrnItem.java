package galena.oreganized.antiques.world.item;

import galena.oreganized.OConstants;
import galena.oreganized.antiques.index.AntiquesDataComponents;
import galena.oreganized.antiques.world.block.entity.UrnContents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber
public class UrnItem {

    public static final ResourceLocation CLOSED_KEY = OConstants.modLoc("closed");

    public static final String ITEM_TOOLTIP = AntiquesDataComponents.URN_CONTENTS.getId().toLanguageKey("item", "items");
    public static final String EXPERIENCE_TOOLTIP = AntiquesDataComponents.URN_CONTENTS.getId().toLanguageKey("item", "experience");

    @SubscribeEvent
    private static void addTooltip(ItemTooltipEvent event) {
        var contents = event.getItemStack().getOrDefault(AntiquesDataComponents.URN_CONTENTS, UrnContents.EMPTY);

        if (!contents.items().isEmpty()) {
            event.getToolTip().add(Component.translatable(ITEM_TOOLTIP, contents.items().size()));
        }

        if (contents.experience() > 0) {
            event.getToolTip().add(Component.translatable(EXPERIENCE_TOOLTIP, contents.experience()));
        }
    }

}
