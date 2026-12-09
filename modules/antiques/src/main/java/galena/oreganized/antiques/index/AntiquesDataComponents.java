package galena.oreganized.antiques.index;

import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.antiques.world.block.entity.UrnContents;
import galena.oreganized.register.DataComponentRegistryHelper;
import net.minecraft.core.component.DataComponentType;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(AntiquesModule.MOD_ID)
public class AntiquesDataComponents {

    private static final DataComponentRegistryHelper DATA_COMPONENTS = AntiquesModule.REGISTRY_HELPER.getDataComponentSubHelper();

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<UrnContents>> URN_CONTENTS = DATA_COMPONENTS.create(
            "urn_contents",
            UrnContents.CODEC,
            UrnContents.STREAM_CODEC
    );


}
