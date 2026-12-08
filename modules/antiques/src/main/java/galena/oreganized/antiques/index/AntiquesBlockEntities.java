package galena.oreganized.antiques.index;

import com.teamabnormals.blueprint.core.util.registry.BlockEntitySubRegistryHelper;
import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.antiques.world.block.entity.UrnBlockEntity;
import java.util.Set;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(AntiquesModule.MOD_ID)
public class AntiquesBlockEntities {

    private static final BlockEntitySubRegistryHelper BLOCK_ENTITIES = AntiquesModule.REGISTRY_HELPER.getBlockEntitySubHelper();

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<UrnBlockEntity>> URN = BLOCK_ENTITIES.createBlockEntity("urn", UrnBlockEntity::new, () ->
            Set.of(AntiquesBlocks.URN.value()));

}
