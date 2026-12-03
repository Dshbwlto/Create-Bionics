
package net.dshbwlto.createbionics.entity.client.oxhauler;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.render.CachedBuffers;
import net.dshbwlto.createbionics.CreateBionics;
import net.dshbwlto.createbionics.Util.BionicsMathUtil;
import net.dshbwlto.createbionics.entity.client.BionicsModelLayers;
import net.dshbwlto.createbionics.entity.custom.OxhaulerEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.checkerframework.checker.units.qual.A;

public class OxhaulerRenderer extends MobRenderer {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart back_master;
    private final ModelPart back;
    private final ModelPart flag;
    public float rot;

    public OxhaulerRenderer(EntityRendererProvider.Context context) {
        super(context, new OxhaulerModel<>(context.bakeLayer(BionicsModelLayers.OXHAULER)), 1.6f);
        this.addLayer(new OxhaulerGlowLayer(this, context.getModelSet()));
        this.addLayer(new OxhaulerColorLayer(this, context.getModelSet()));
        ModelPart modelpart = context.bakeLayer(BionicsModelLayers.OXHAULER_BANNER);
        this.root = modelpart.getChild("root");
        this.body = modelpart.getChild("root").getChild("body");
        this.back_master = modelpart.getChild("root").getChild("body").getChild("back_master");
        this.back = modelpart.getChild("root").getChild("body").getChild("back_master").getChild("back");
        this.flag = modelpart.getChild("root").getChild("body").getChild("back_master").getChild("back").getChild("flag");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));

        PartDefinition back_master = body.addOrReplaceChild("back_master", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 9.0F));

        PartDefinition back = back_master.addOrReplaceChild("back", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1309F, 0.0F, 0.0F));

        PartDefinition flag = back.addOrReplaceChild("flag", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 9.0F, 26.0F, -0.9163F, 0.0F, 0.0F));

        PartDefinition cube_r1 = flag.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 40.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.5708F, 0.0F, -1.5708F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public ResourceLocation getTextureLocation(Entity entity) {
        OxhaulerEntity oxhauler = (OxhaulerEntity) entity;
        return ResourceLocation.fromNamespaceAndPath(CreateBionics.MOD_ID, "textures/item/entity/oxhauler/oxhauler_" + oxhauler.getTypeVariant() + ".png");
    }

    @Override
    public void render(LivingEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        OxhaulerEntity oxhauler = (OxhaulerEntity) entity;
        if (oxhauler.y0 > 10000000) {
            oxhauler.y0 = 0;
        } else if (oxhauler.isInInventoryScreen){
            oxhauler.y0 += 0.04f * BionicsMathUtil.adjustForFrameRate();
        } else {
            oxhauler.y0 += 0.4f * BionicsMathUtil.adjustForFrameRate();
        }
        if (entity.isPassenger()) {
            poseStack.translate(0, -6 / 16f, 0);
        }

        if (oxhauler.getFuel() > 0) {
            CachedBuffers.partial(PartialModel.of(oxhauler.getFuel() < 12000
                            ? CreateBionics.asResource("item/oxhauler_fire")
                            : CreateBionics.asResource("item/oxhauler_soul_fire")), entity.getBlockStateOn())
                    .rotate(Direction.Axis.Y, -entityYaw * Mth.PI / 180)
                    .translate(-0.75, 0.75, -0.5)
                    .light(15728880)
                    .renderInto(poseStack, buffer.getBuffer(RenderType.cutout()));
        }
        ItemStack bannerStack = oxhauler.getBannerStack();
        if (!bannerStack.is(Items.DIRT) && !bannerStack.is(Items.AIR) && oxhauler.getAssembly() > 0) {
            rot = Mth.rotLerp(0.01f, rot, -entity.getPreciseBodyRotation(AnimationTickHolder.getPartialTicks(entity.level()))) * Mth.PI / 180;
            BannerItem item = (BannerItem) bannerStack.getItem();
            this.root.xRot = Mth.PI;
            if (oxhauler.isInInventoryScreen) {
                this.root.yRot = -entity.getPreciseBodyRotation(1) * Mth.PI / 180;
            } else {
                this.root.yRot = -entity.getPreciseBodyRotation(AnimationTickHolder.getPartialTicks()) * Mth.PI / 180;
            }
            this.flag.xScale = 2/3f;
            this.flag.yScale = 2/3f;
            this.flag.zScale = 2/3f;
            this.flag.yRot = Mth.sin((AnimationTickHolder.getTicks() + AnimationTickHolder.getPartialTicks()) / 10) * Mth.PI / 180;
            BannerRenderer.renderPatterns(poseStack, buffer, packedLight, 0, this.root, ModelBakery.BANNER_BASE, true,
                    item.getColor(), (BannerPatternLayers) bannerStack.get(DataComponents.BANNER_PATTERNS));
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public boolean shouldRender(Entity livingEntity, Frustum camera, double camX, double camY, double camZ) {
        return true;
    }
}
