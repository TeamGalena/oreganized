package galena.oreganized.antiques.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import galena.oreganized.antiques.index.AntiquesEntities;
import galena.oreganized.antiques.world.entity.SilverPlatterEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(Dist.CLIENT)
public class SilverPlatterRender extends ItemFrameRenderer<SilverPlatterEntity> {

    private static final ModelResourceLocation MODEL_LOCATION = new ModelResourceLocation(AntiquesEntities.SILVER_PLATTER.getId().withPrefix("block/"), "standalone");

    private final ItemRenderer itemRenderer;
    private final BlockRenderDispatcher blockRenderer;

    public SilverPlatterRender(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
        this.blockRenderer = context.getBlockRenderDispatcher();
    }


    @Override
    public void render(SilverPlatterEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        var direction = entity.getDirection();
        poseStack.pushPose();
        var offset = getRenderOffset(entity, partialTicks);
        poseStack.translate(-offset.x(), -offset.y(), -offset.z());

        poseStack.translate(direction.getStepX() * 0.46875, direction.getStepY() * 0.46875, direction.getStepZ() * 0.46875);
        poseStack.mulPose(Axis.XP.rotationDegrees(entity.getXRot()));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entity.getYRot()));

        renderPlatter(poseStack, buffer, packedLight);
        renderItem(entity, poseStack, buffer, packedLight);

        poseStack.popPose();
    }

    private void renderItem(SilverPlatterEntity entity, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        var stack = entity.getItem();
        if (stack.isEmpty()) return;
        var rotation = entity.getRotation() % 4;
        poseStack.mulPose(Axis.ZP.rotationDegrees(rotation * 45));
        poseStack.translate(0.0F, 0.0F, 0.4175F);
        poseStack.scale(0.5F, 0.5F, 0.5F);
        itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED, packedLight, OverlayTexture.NO_OVERLAY, poseStack, buffer, entity.level(), entity.getId());
    }

    private void renderPlatter(PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        var modelmanager = blockRenderer.getBlockModelShaper().getModelManager();

        poseStack.translate(-0.5F, -0.5F, -0.5F);
        poseStack.mulPose(Axis.XP.rotationDegrees(-90));
        poseStack.translate(0, -1, 0);
        this.blockRenderer.getModelRenderer().renderModel(
                poseStack.last(),
                buffer.getBuffer(Sheets.cutoutBlockSheet()),
                null,
                modelmanager.getModel(MODEL_LOCATION),
                1.0F, 1.0F, 1.0F,
                packedLight, OverlayTexture.NO_OVERLAY
        );

        poseStack.popPose();
    }


    @SubscribeEvent
    private static void registerModel(ModelEvent.RegisterAdditional event) {
        event.register(MODEL_LOCATION);
    }

}
