package galena.oreganized.antiques.index;

import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.register.SimpleRegistryHelper;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(AntiquesModule.MOD_ID)
public class AntiquesAttachmentTypes {

    private static final SimpleRegistryHelper<AttachmentType<?>> ATTACHMENT_TYPES = AntiquesModule.REGISTRY_HELPER.getAttachmentTypeSubHelper();

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Optional<BlockPos>>> CONSUMED_BY_URN =
            ATTACHMENT_TYPES.create("consumed_by_urn", $ -> AttachmentType
                    .<Optional<BlockPos>>builder(Optional::empty)
                    .sync(ByteBufCodecs.optional(BlockPos.STREAM_CODEC))
                    .build()
            );

}
