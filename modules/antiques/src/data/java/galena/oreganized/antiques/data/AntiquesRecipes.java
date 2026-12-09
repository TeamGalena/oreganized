package galena.oreganized.antiques.data;

import static com.tterrag.registrate.providers.RegistrateRecipeProvider.has;
import static net.minecraft.data.recipes.ShapedRecipeBuilder.shaped;

import galena.oreganized.antiques.AntiquesModule;
import galena.oreganized.antiques.index.AntiquesBlocks;
import galena.oreganized.antiques.index.AntiquesItems;
import galena.oreganized.antiques.index.AntiquesTags;
import galena.oreganized.argentum.index.ArgentumTags;
import galena.oreganized.data.ODatagen;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.common.Mod;

@Mod(AntiquesModule.MOD_ID)
public class AntiquesRecipes {

    public AntiquesRecipes() {
        ODatagen.addRecipeProvider(this::generate);
    }

    private void generate(RecipeOutput output) {
        shaped(RecipeCategory.DECORATIONS, AntiquesItems.SILVER_PLATTER)
                .define('P', AntiquesTags.Items.PRESSURE_PLATES)
                .define('S', ArgentumTags.Items.NUGGETS_SILVER)
                .pattern("SSS")
                .pattern("SPS")
                .pattern("SSS")
                .unlockedBy("has_silver", has(ArgentumTags.Items.NUGGETS_SILVER))
                .save(output);

        shaped(RecipeCategory.DECORATIONS, AntiquesBlocks.URN)
                .define('P', Blocks.FLOWER_POT)
                .define('S', ArgentumTags.Items.INGOTS_SILVER)
                .pattern("SSS")
                .pattern("SPS")
                .pattern("SSS")
                .unlockedBy("has_silver", has(ArgentumTags.Items.NUGGETS_SILVER))
                .save(output);
    }

}
