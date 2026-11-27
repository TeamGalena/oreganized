package galena.oreganized.config;

import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class CoreConfigModule implements ConfigModule {

    static final String CONFIG_KEY = "core";

    @Override
    public void create(ModularConfig.Builder builder) {
        builder.module(ModConfig.Type.CLIENT, CONFIG_KEY, Client::new);
    }

    public static class Client {

        public final ModConfigSpec.ConfigValue<Boolean> enablePonders;

        private Client(ModConfigSpec.Builder builder) {
            enablePonders = builder.comment("Register ponder scenes")
                    .define("enablePonders", true);
        }
    }

}
