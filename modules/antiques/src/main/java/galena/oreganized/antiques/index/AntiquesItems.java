package galena.oreganized.antiques.index;

import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.antiques.world.item.SilverPlatterItem;
import galena.oreganized.register.ItemRegistryHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredItem;

@Mod(AntiquesModule.MOD_ID)
public class AntiquesItems {

    private static final ItemRegistryHelper ITEMS = AntiquesModule.REGISTRY_HELPER.getItemSubHelper();

    public static final DeferredItem<Item> MUSIC_DISC_RADIO = ITEMS.createItem("music_disc_radio",
            () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(AntiquesSongs.RADIO)));

    public static final DeferredItem<Item> SILVER_PLATTER = ITEMS.createItem("silver_platter",
            () -> new SilverPlatterItem(new Item.Properties().stacksTo(16)));

}
