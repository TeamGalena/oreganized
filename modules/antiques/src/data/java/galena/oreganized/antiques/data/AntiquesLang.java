package galena.oreganized.antiques.data;


import static galena.oreganized.data.extensions.OLangExtensions.addDisc;
import static galena.oreganized.data.extensions.OLangExtensions.autoTranslate;

import com.tterrag.registrate.providers.RegistrateLangProvider;
import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.antiques.index.AntiquesBlocks;
import galena.oreganized.antiques.index.AntiquesEntities;
import galena.oreganized.antiques.index.AntiquesItems;
import galena.oreganized.antiques.index.AntiquesTags;
import galena.oreganized.antiques.world.item.UrnItem;
import galena.oreganized.data.ODatagen;
import net.neoforged.fml.common.Mod;

@Mod(AntiquesModule.MOD_ID)
public class AntiquesLang {

    public AntiquesLang() {
        ODatagen.addLangProvider(this::generate);
    }

    private void generate(RegistrateLangProvider provider) {
        provider.addBlock(AntiquesBlocks.ANTIQUES_PILE, "Tarnished Antiques");
        autoTranslate(provider, AntiquesBlocks.URN);

        addDisc(provider, AntiquesItems.MUSIC_DISC_RADIO, "Firch", "radio");
        autoTranslate(provider, AntiquesItems.SILVER_PLATTER);

        provider.addEntityType(AntiquesEntities.SILVER_PLATTER::value);

        provider.add(AntiquesTags.Items.PRESSURE_PLATES, "Pressure Plates");

        provider.add(UrnItem.ITEM_TOOLTIP, "%s item(s) stored");
        provider.add(UrnItem.EXPERIENCE_TOOLTIP, "%s xp point(s) stored");
    }

}
