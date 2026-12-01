package net.hydra.jojomod.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public final class StandIndicatorsRenderer {

    private StandIndicatorsRenderer() {
    }


    public static void renderSimpleIconOnTop(LivingEntity LE, PoseStack matrixStack, MultiBufferSource bufferSource, EntityRenderDispatcher renderDispatcher,
                                             float nameTagOffset, float size, ResourceLocation ICON) {
        matrixStack.pushPose();

        float height = (LE.getNameTagOffsetY() + nameTagOffset);

        // Orient the texture
        matrixStack.scale(1, 1, 1);
        matrixStack.translate(0, height, 0);
        matrixStack.mulPose(renderDispatcher.cameraOrientation());
        matrixStack.mulPose(Axis.YP.rotationDegrees(180.0F));

        // Draw flat quad here
        VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityTranslucent(ICON)).color(1.0f, 1.0f, 1.0f, 1.0f);
        Matrix4f matrix = matrixStack.last().pose();
        com.mojang.blaze3d.vertex.PoseStack.Pose normal = matrixStack.last();

        vertexConsumer.addVertex(matrix, -size, -size, 0.0f).setColor(255, 255, 255, 255).setUv(0.0f, 1.0f).setOverlay(OverlayTexture.NO_OVERLAY).setLight(15728880).setNormal(normal, 0, 0, -1);
        vertexConsumer.addVertex(matrix, size, -size, 0.0f).setColor(255, 255, 255, 255).setUv(1.0f, 1.0f).setOverlay(OverlayTexture.NO_OVERLAY).setLight(15728880).setNormal(normal, 0, 0, -1);
        vertexConsumer.addVertex(matrix, size, size, 0.0f).setColor(255, 255, 255, 255).setUv(1.0f, 0.0f).setOverlay(OverlayTexture.NO_OVERLAY).setLight(15728880).setNormal(normal, 0, 0, -1);
        vertexConsumer.addVertex(matrix, -size, size, 0.0f).setColor(255, 255, 255, 255).setUv(0.0f, 0.0f).setOverlay(OverlayTexture.NO_OVERLAY).setLight(15728880).setNormal(normal, 0, 0, -1);


        RenderSystem.enableDepthTest();
        matrixStack.popPose();
    }

}
