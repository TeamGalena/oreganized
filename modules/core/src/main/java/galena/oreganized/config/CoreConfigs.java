package galena.oreganized.config;

import net.neoforged.fml.config.ModConfig;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class CoreConfigs {

    public static final CoreConfigModule.Client CLIENT = OreganizedConfigs.configModule(ModConfig.Type.CLIENT, CoreConfigModule.CONFIG_KEY);

}
