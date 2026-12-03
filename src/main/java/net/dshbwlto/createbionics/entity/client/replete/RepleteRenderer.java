package net.dshbwlto.createbionics.entity.client.replete;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.platform.NeoForgeCatnipServices;
import net.dshbwlto.createbionics.BionicsClientConfig;
import net.dshbwlto.createbionics.CreateBionics;
import net.dshbwlto.createbionics.entity.client.BionicsModelLayers;
import net.dshbwlto.createbionics.entity.custom.RepleteEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.fluids.FluidStack;

public class RepleteRenderer extends MobRenderer {

    public RepleteRenderer(EntityRendererProvider.Context context) {
        super (context, new RepleteModel<>(context.bakeLayer(BionicsModelLayers.REPLETE)), 2.5f);
        this.addLayer(new RepleteGlowLayer(this, context.getModelSet()));
    }

    @Override
    public ResourceLocation getTextureLocation(Entity entity) {
        RepleteEntity replete = (RepleteEntity) entity;
        return BionicsClientConfig.arachnophobia ? ResourceLocation.fromNamespaceAndPath(CreateBionics.MOD_ID, "textures/item/entity/replete/replete_alt.png")
                : ResourceLocation.fromNamespaceAndPath(CreateBionics.MOD_ID, "textures/item/entity/replete/replete_" + replete.getTypeVariant() + ".png");
    }

    @Override
    public void render(LivingEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        RepleteEntity replete = (RepleteEntity) entity;

        if (!replete.isSitting()) {
            if (replete.getYOffs() > 0) {
                replete.setYOffs((replete.getYOffs() - 0.03f * partialTicks));
            }
        } else {
            if (replete.getYOffs() < 1) {
                replete.setYOffs(replete.getYOffs() + 0.03f * partialTicks);
            }
        }

        if (replete.getHealth() == 0) {
            return;
        }

        if (!replete.isInPonderScene) {
            FluidStack fluidStack = replete.getSynchedFluid();
            if (fluidStack.isEmpty())
                return;
            float height = (fluidStack.getAmount() / 160000f) * -4.5f;
            replete.fluidHeight = Mth.approach(replete.fluidHeight, height, 0.01f);
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(-replete.tailHandler.yRot));
            poseStack.translate(0, 38 / 16f - replete.fluidHeight - replete.getYOffs(), -7 / 8f);
            NeoForgeCatnipServices.FLUID_RENDERER.renderFluidBox(fluidStack, -15 / 16f, height, -15 / 16f, 15 / 16f, 0, 15 / 16f, buffer,
                    poseStack, packedLight, false, true);
            poseStack.popPose();
        } else {
            FluidStack fluidStack = replete.ponderFluidStack;
            if (fluidStack.isEmpty())
                return;
            float height = (fluidStack.getAmount() / 160000f) * -4.5f;
            replete.fluidHeight = Mth.lerp(0.1f, replete.fluidHeight, height);
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(-replete.tailHandler.yRot));
            poseStack.translate(14/16f, 38 / 16f - replete.fluidHeight - replete.getYOffs(), 0);
            NeoForgeCatnipServices.FLUID_RENDERER.renderFluidBox(fluidStack, -15 / 16f, replete.fluidHeight, -15 / 16f, 15 / 16f, 0, 15 / 16f, buffer,
                    poseStack, packedLight, false, true);
            poseStack.popPose();
        }
    }

    @Override
    public boolean shouldRender(Entity livingEntity, Frustum camera, double camX, double camY, double camZ) {
        return true;
    }
}