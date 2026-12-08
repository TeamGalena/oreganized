package galena.oreganized.antiques.data;

import com.tterrag.registrate.providers.RegistrateItemTagsProvider;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.antiques.index.AntiquesItems;
import galena.oreganized.antiques.index.AntiquesTags;
import galena.oreganized.data.ODatagen;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.Tags;

@Mod(AntiquesModule.MOD_ID)
public class AntiquesTagsGen {

    public AntiquesTagsGen() {
        ODatagen.addItemTagProvider(this::items);
        ODatagen.addEntityTagProvider(this::entities);
    }

    private void items(RegistrateItemTagsProvider provider) {
        provider.addTag(Tags.Items.MUSIC_DISCS).add(AntiquesItems.MUSIC_DISC_RADIO.getKey());
        provider.addTag(AntiquesTags.Items.PRESSURE_PLATES)
                .add(Items.POLISHED_BLACKSTONE_PRESSURE_PLATE)
                .add(Items.HEAVY_WEIGHTED_PRESSURE_PLATE)
                .add(Items.LIGHT_WEIGHTED_PRESSURE_PLATE)
                .add(Items.STONE_PRESSURE_PLATE)
                .addTag(ItemTags.WOODEN_PRESSURE_PLATES);
    }

    private void entities(RegistrateTagsProvider.IntrinsicImpl<EntityType<?>> provider) {
        provider.addTag(AntiquesTags.Entities.URN_BLACKLIST);
    }

}
