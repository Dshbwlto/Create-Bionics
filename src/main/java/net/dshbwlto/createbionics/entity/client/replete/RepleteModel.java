
package net.dshbwlto.createbionics.entity.client.replete;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.dshbwlto.createbionics.BionicsClientConfig;
import net.dshbwlto.createbionics.Util.BionicsMathUtil;
import net.dshbwlto.createbionics.entity.custom.RepleteEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class RepleteModel<T extends RepleteEntity> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final ModelPart root_alt;
    private final ModelPart root_util;
    private final ModelPart body;
    private final ModelPart stand;

    private final ModelPart tank;
    private final ModelPart tank_single;
    private final ModelPart tank_3;
    private final ModelPart tank_4;
    private final ModelPart tank_5;
    private final ModelPart tank_bottom;
    private final ModelPart tank_cap;
    private final ModelPart tank_top;

    private final ModelPart leg_l1;
    private final ModelPart leg_r1;
    private final ModelPart leg_l2;
    private final ModelPart leg_r2;
    private final ModelPart leg_l3;
    private final ModelPart leg_r3;

    private final ModelPart leg_l1_a;
    private final ModelPart leg_r1_a;
    private final ModelPart leg_l2_a;
    private final ModelPart leg_r2_a;
    private final ModelPart leg_l3_a;
    private final ModelPart leg_r3_a;

    private final ModelPart leg_l1_c;
    private final ModelPart leg_r1_c;
    private final ModelPart leg_l2_c;
    private final ModelPart leg_r2_c;
    private final ModelPart leg_l3_c;
    private final ModelPart leg_r3_c;

    private final ModelPart pump;
    private final ModelPart gear;
    private final ModelPart dial_fuel;
    private final ModelPart dial_fluid;

    public float x_l1 = 0;
    public float x_r1 = 0;
    public float x_l2 = 0;
    public float x_r2 = 0;
    public float x_l3 = 0;
    public float x_r3 = 0;

    public float y_l1 = 0;
    public float y_r1 = 0;
    public float y_l2 = 0;
    public float y_r2 = 0;
    public float y_l3 = 0;
    public float y_r3 = 0;

    public float z_l1 = 0;
    public float z_r1 = 0;
    public float z_l2 = 0;
    public float z_r2 = 0;
    public float z_l3 = 0;
    public float z_r3 = 0;

    public RepleteModel(ModelPart root) {
        this.root = root.getChild("root");
        this.root_util = this.root.getChild("root_util");
        this.root_alt = this.root.getChild("alt");
        this.body = this.root.getChild("root_util").getChild("body");
        this.stand = this.root.getChild("root_util").getChild("body").getChild("stand");

        this.tank = this.root.getChild("root_util").getChild("tank");
        this.tank_single = this.root.getChild("root_util").getChild("tank").getChild("tank_single");
        this.tank_3 = this.root.getChild("root_util").getChild("tank").getChild("tank_3");
        this.tank_4 = this.root.getChild("root_util").getChild("tank").getChild("tank_4");
        this.tank_5 = this.root.getChild("root_util").getChild("tank").getChild("tank_5");
        this.tank_bottom = this.root.getChild("root_util").getChild("tank").getChild("tank_bottom");
        this.tank_cap = this.root.getChild("root_util").getChild("tank").getChild("tank_cap");
        this.tank_top = this.root.getChild("root_util").getChild("tank").getChild("tank_cap").getChild("tank_top");

        this.leg_l1 = this.root.getChild("root_util").getChild("body").getChild("leg_l1");
        this.leg_r1 = this.root.getChild("root_util").getChild("body").getChild("leg_r1");
        this.leg_l2 = this.root.getChild("root_util").getChild("body").getChild("leg_l2");
        this.leg_r2 = this.root.getChild("root_util").getChild("body").getChild("leg_r2");
        this.leg_l3 = this.root.getChild("root_util").getChild("body").getChild("leg_l3");
        this.leg_r3 = this.root.getChild("root_util").getChild("body").getChild("leg_r3");

        this.leg_l1_a = this.root.getChild("root_util").getChild("body").getChild("leg_l1").getChild("leg_l1_a");
        this.leg_r1_a = this.root.getChild("root_util").getChild("body").getChild("leg_r1").getChild("leg_r1_a");
        this.leg_l2_a = this.root.getChild("root_util").getChild("body").getChild("leg_l2").getChild("leg_l2_a");
        this.leg_r2_a = this.root.getChild("root_util").getChild("body").getChild("leg_r2").getChild("leg_r2_a");
        this.leg_l3_a = this.root.getChild("root_util").getChild("body").getChild("leg_l3").getChild("leg_l3_a");
        this.leg_r3_a = this.root.getChild("root_util").getChild("body").getChild("leg_r3").getChild("leg_r3_a");

        this.leg_l1_c = this.root.getChild("root_util").getChild("body").getChild("leg_l1").getChild("leg_l1_a").getChild("leg_l1_b").getChild("leg_l1_c");
        this.leg_r1_c = this.root.getChild("root_util").getChild("body").getChild("leg_r1").getChild("leg_r1_a").getChild("leg_r1_b").getChild("leg_r1_c");
        this.leg_l2_c = this.root.getChild("root_util").getChild("body").getChild("leg_l2").getChild("leg_l2_a").getChild("leg_l2_b").getChild("leg_l2_c");
        this.leg_r2_c = this.root.getChild("root_util").getChild("body").getChild("leg_r2").getChild("leg_r2_a").getChild("leg_r2_b").getChild("leg_r2_c");
        this.leg_l3_c = this.root.getChild("root_util").getChild("body").getChild("leg_l3").getChild("leg_l3_a").getChild("leg_l3_b").getChild("leg_l3_c");
        this.leg_r3_c = this.root.getChild("root_util").getChild("body").getChild("leg_r3").getChild("leg_r3_a").getChild("leg_r3_b").getChild("leg_r3_c");

        this.pump = this.root.getChild("root_util").getChild("body").getChild("pump_case").getChild("pump");
        this.gear = this.root.getChild("root_util").getChild("body").getChild("pump_case").getChild("pump").getChild("gear");
        this.dial_fuel = this.root.getChild("root_util").getChild("body").getChild("carapace").getChild("carapace_l").getChild("dial_fuel");
        this.dial_fluid = this.root.getChild("root_util").getChild("body").getChild("carapace").getChild("carapace_r").getChild("dial_fluid");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition root_util = root.addOrReplaceChild("root_util", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, -13.0F));

        PartDefinition body = root_util.addOrReplaceChild("body", CubeListBuilder.create().texOffs(146, 92).addBox(-14.0F, -10.5F, 7.0F, 28.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(146, 92).addBox(-14.0F, -4.5F, 7.0F, 28.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(82, 102).addBox(-12.0F, -2.5F, 9.0F, 24.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(82, 102).addBox(-12.0F, 0.5F, -4.0F, 24.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(82, 102).addBox(-12.0F, 4.0F, -19.0F, 24.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(146, 92).addBox(-14.0F, -1.5F, -6.0F, 28.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(146, 92).addBox(-14.0F, -7.5F, -6.0F, 28.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(146, 92).addBox(-14.0F, 2.0F, -21.0F, 28.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(146, 92).addBox(-14.0F, -4.0F, -21.0F, 28.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(114, 44).addBox(0.0F, 6.5F, -4.5F, 2.0F, 11.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -19.0F, 13.75F, 0.3054F, -0.7854F, -0.2007F));

        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(114, 44).addBox(-2.0F, 6.5F, -4.5F, 2.0F, 11.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -19.0F, 13.75F, 0.3054F, 0.7854F, 0.2007F));

        PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(75, 73).addBox(-2.0F, 10.0F, -56.0F, 4.0F, 9.0F, 63.0F, new CubeDeformation(0.0F))
                .texOffs(1, 106).mirror().addBox(9.5F, 9.5F, -42.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 102).mirror().addBox(3.5F, 9.5F, -55.5F, 7.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(1, 106).addBox(-10.5F, 9.5F, -42.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 102).addBox(-10.5F, 9.5F, -55.5F, 7.0F, 4.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(83, 9).addBox(-10.5F, 14.5F, -55.5F, 21.0F, 2.0F, 17.0F, new CubeDeformation(0.0F))
                .texOffs(0, 174).addBox(-10.0F, 4.0F, -55.0F, 20.0F, 13.0F, 60.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -19.0F, 13.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(12, 48).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 49).addBox(-1.5F, -2.0F, 3.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(22, 49).addBox(-1.5F, -2.0F, 1.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 48).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.177F, 18.7472F, 1.0036F, 0.0F, 0.0F));

        PartDefinition cube_r5 = body.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(115, 28).addBox(-9.0F, -3.5F, -4.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(115, 28).addBox(7.0F, -3.5F, -4.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.177F, 18.7472F, 1.1345F, 0.0F, 0.0F));

        PartDefinition carapace = body.addOrReplaceChild("carapace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -20.0F, 13.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition carapace_l = carapace.addOrReplaceChild("carapace_l", CubeListBuilder.create().texOffs(0, 9).addBox(0.0F, 0.0F, -33.0F, 13.0F, 4.0F, 56.0F, new CubeDeformation(0.0F))
                .texOffs(-10, 129).addBox(1.0F, 0.5F, -28.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(2, 138).addBox(2.0F, 0.0F, -19.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(2, 138).addBox(2.0F, 0.0F, -27.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(2, 130).addBox(2.0F, 0.0F, -27.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(2, 130).addBox(10.0F, 0.0F, -27.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(146, 122).addBox(3.0F, 0.0F, 3.0F, 6.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, -23.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition dial_fuel = carapace_l.addOrReplaceChild("dial_fuel", CubeListBuilder.create().texOffs(0, 149).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 0.25F, -25.0F));

        PartDefinition carapace_r = carapace.addOrReplaceChild("carapace_r", CubeListBuilder.create().texOffs(0, 69).addBox(-13.0F, 0.0F, -33.001F, 13.0F, 4.0F, 56.0F, new CubeDeformation(0.0F))
                .texOffs(146, 122).addBox(-10.0F, 0.0F, 3.0F, 6.0F, 2.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(2, 130).addBox(-2.0F, 0.0F, -27.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(2, 130).addBox(-10.0F, 0.0F, -27.0F, 0.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(2, 138).addBox(-10.0F, 0.0F, -27.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(2, 138).addBox(-10.0F, 0.0F, -19.0F, 8.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(-10, 139).addBox(-11.0F, 0.5F, -28.0F, 10.0F, 0.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(146, 122).mirror().addBox(-9.0F, 0.0F, 3.0F, 6.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.0F, -23.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition dial_fluid = carapace_r.addOrReplaceChild("dial_fluid", CubeListBuilder.create().texOffs(0, 149).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 0.25F, -25.0F));

        PartDefinition stand = body.addOrReplaceChild("stand", CubeListBuilder.create().texOffs(0, 129).addBox(-6.0F, 31.0F, -29.0F, 12.0F, 2.0F, 34.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -19.0F, 13.0F));

        PartDefinition cube_r6 = stand.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 69).addBox(-1.0F, 19.0F, -22.0F, 2.0F, 14.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition leg_l1 = body.addOrReplaceChild("leg_l1", CubeListBuilder.create(), PartPose.offset(12.0F, 0.0F, -18.0F));

        PartDefinition leg_l1_a = leg_l1.addOrReplaceChild("leg_l1_a", CubeListBuilder.create().texOffs(84, 28).addBox(-2.0F, -2.0F, -2.0F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 44).addBox(4.0F, -2.5F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3927F, 0.0F));

        PartDefinition leg_l1_b = leg_l1_a.addOrReplaceChild("leg_l1_b", CubeListBuilder.create().texOffs(58, 154).addBox(-2.0F, -3.0F, -3.0F, 16.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 0.0F, 1.5F, 0.0F, 0.0F, -0.7854F));

        PartDefinition leg_l1_c = leg_l1_b.addOrReplaceChild("leg_l1_c", CubeListBuilder.create(), PartPose.offset(13.0F, 0.0F, -1.5F));

        PartDefinition bone12 = leg_l1_c.addOrReplaceChild("bone12", CubeListBuilder.create().texOffs(36, 165).addBox(-2.0F, -2.0F, -2.5F, 27.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(26, 69).addBox(-2.0F, -1.0F, -1.5F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.8762F));

        PartDefinition leg_r1 = body.addOrReplaceChild("leg_r1", CubeListBuilder.create(), PartPose.offset(-12.0F, 0.0F, -18.0F));

        PartDefinition leg_r1_a = leg_r1.addOrReplaceChild("leg_r1_a", CubeListBuilder.create().texOffs(84, 28).addBox(-4.0F, -2.0F, -2.0F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 44).addBox(-9.0F, -2.5F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));

        PartDefinition leg_r1_b = leg_r1_a.addOrReplaceChild("leg_r1_b", CubeListBuilder.create().texOffs(58, 154).mirror().addBox(-14.0F, -3.0F, -3.0F, 16.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.5F, 0.0F, 1.5F, 0.0F, 0.0F, 0.7854F));

        PartDefinition leg_r1_c = leg_r1_b.addOrReplaceChild("leg_r1_c", CubeListBuilder.create(), PartPose.offset(-13.0F, 0.0F, -1.5F));

        PartDefinition bone10 = leg_r1_c.addOrReplaceChild("bone10", CubeListBuilder.create().texOffs(36, 165).mirror().addBox(-25.0F, -2.0F, -2.5F, 27.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(26, 69).mirror().addBox(-10.0F, -1.0F, -1.5F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.8762F));

        PartDefinition leg_l2 = body.addOrReplaceChild("leg_l2", CubeListBuilder.create(), PartPose.offset(12.0F, -3.5F, -3.0F));

        PartDefinition leg_l2_a = leg_l2.addOrReplaceChild("leg_l2_a", CubeListBuilder.create().texOffs(84, 28).addBox(-2.0F, -2.0F, -2.0F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 44).addBox(4.0F, -2.5F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leg_l2_b = leg_l2_a.addOrReplaceChild("leg_l2_b", CubeListBuilder.create().texOffs(58, 145).addBox(-2.0F, -3.0F, -3.0F, 16.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 0.0F, 1.5F, 0.0F, 0.0F, -1.0036F));

        PartDefinition leg_l2_c = leg_l2_b.addOrReplaceChild("leg_l2_c", CubeListBuilder.create(), PartPose.offset(12.0F, 0.0F, -1.5F));

        PartDefinition bone8 = leg_l2_c.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(32, 165).addBox(-2.0F, -2.0F, -2.5F, 31.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(26, 69).addBox(-2.0F, -1.0F, -1.5F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.2253F));

        PartDefinition leg_r2 = body.addOrReplaceChild("leg_r2", CubeListBuilder.create(), PartPose.offset(-12.0F, -3.5F, -3.0F));

        PartDefinition leg_r2_a = leg_r2.addOrReplaceChild("leg_r2_a", CubeListBuilder.create().texOffs(84, 28).addBox(-4.0F, -2.0F, -2.0F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 44).addBox(-9.0F, -2.5F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leg_r2_b = leg_r2_a.addOrReplaceChild("leg_r2_b", CubeListBuilder.create().texOffs(58, 145).mirror().addBox(-14.0F, -3.0F, -3.0F, 16.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.5F, 0.0F, 1.5F, 0.0F, 0.0F, 1.0036F));

        PartDefinition leg_r2_c = leg_r2_b.addOrReplaceChild("leg_r2_c", CubeListBuilder.create(), PartPose.offset(-12.0F, 0.0F, -1.5F));

        PartDefinition bone6 = leg_r2_c.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(32, 165).mirror().addBox(-29.0F, -2.0F, -2.5F, 31.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(26, 69).mirror().addBox(-10.0F, -1.0F, -1.5F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.2253F));

        PartDefinition leg_l3 = body.addOrReplaceChild("leg_l3", CubeListBuilder.create(), PartPose.offset(12.0F, -6.5F, 10.0F));

        PartDefinition leg_l3_a = leg_l3.addOrReplaceChild("leg_l3_a", CubeListBuilder.create().texOffs(82, 28).addBox(-2.0F, -2.0F, -2.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 44).addBox(6.0F, -2.5F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

        PartDefinition leg_l3_b = leg_l3_a.addOrReplaceChild("leg_l3_b", CubeListBuilder.create().texOffs(95, 86).addBox(-2.0F, -3.0F, -3.0F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(98, 4).addBox(4.0F, -2.0F, -2.0F, 27.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(52, 0).mirror().addBox(4.0F, 2.0F, -3.0F, 27.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(52, 0).addBox(4.0F, -3.0F, -3.0F, 27.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(124, 146).addBox(31.0F, -3.0F, -3.0F, 8.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5F, 0.0F, 1.5F, 0.0F, 0.0F, -1.1781F));

        PartDefinition leg_l3_c = leg_l3_b.addOrReplaceChild("leg_l3_c", CubeListBuilder.create(), PartPose.offset(37.0F, 0.0F, -1.5F));

        PartDefinition bone2 = leg_l3_c.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(0, 165).addBox(-2.0F, -2.0F, -2.5F, 63.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(26, 69).addBox(-2.0F, -1.0F, -1.5F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.2689F));

        PartDefinition leg_r3 = body.addOrReplaceChild("leg_r3", CubeListBuilder.create(), PartPose.offset(-12.0F, -6.5F, 10.0F));

        PartDefinition leg_r3_a = leg_r3.addOrReplaceChild("leg_r3_a", CubeListBuilder.create().texOffs(82, 28).addBox(-6.0F, -2.0F, -2.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 44).addBox(-11.0F, -2.5F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

        PartDefinition leg_r3_b = leg_r3_a.addOrReplaceChild("leg_r3_b", CubeListBuilder.create().texOffs(124, 146).mirror().addBox(-39.0F, -3.0F, -3.0F, 8.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(98, 4).addBox(-31.0F, -2.0F, -2.0F, 27.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(52, 0).mirror().addBox(-31.0F, -3.0F, -3.0F, 27.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(52, 0).addBox(-31.0F, 2.0F, -3.0F, 27.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(95, 86).addBox(-4.0F, -3.0F, -3.0F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5F, 0.0F, 1.5F, 0.0F, 0.0F, 1.1781F));

        PartDefinition leg_r3_c = leg_r3_b.addOrReplaceChild("leg_r3_c", CubeListBuilder.create(), PartPose.offset(-37.0F, 0.0F, -1.5F));

        PartDefinition bone4 = leg_r3_c.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(0, 165).mirror().addBox(-61.0F, -2.0F, -2.5F, 63.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(26, 69).mirror().addBox(-10.0F, -1.0F, -1.5F, 12.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.2689F));

        PartDefinition pump_case = body.addOrReplaceChild("pump_case", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -6.65F, -6.5F, 0.2182F, 0.0F, 0.0F));

        PartDefinition cube_r7 = pump_case.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(146, 73).mirror().addBox(-4.0F, 0.0F, 0.0F, 18.0F, 12.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0F, -10.5F, 13.95F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r8 = pump_case.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(32, 75).addBox(-5.0F, -3.2164F, -6.2263F, 10.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, -3.25F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r9 = pump_case.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(32, 75).addBox(-5.0F, -3.2164F, -6.2263F, 10.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, 17.75F, -1.5708F, 0.0F, 0.0F));

        PartDefinition pump = pump_case.addOrReplaceChild("pump", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r10 = pump.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(82, 110).addBox(-6.0F, -16.2164F, -6.9763F, 12.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r11 = pump.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(82, 110).addBox(-6.0F, -3.0F, -6.0F, 12.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition gear = pump.addOrReplaceChild("gear", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r12 = gear.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(82, 73).addBox(-9.0F, -13.0F, -1.5F, 18.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(82, 73).addBox(-9.0F, -13.0F, -1.5F, 18.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -2.3562F));

        PartDefinition cube_r13 = gear.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(82, 73).addBox(-9.0F, -13.0F, -1.5F, 18.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 3.1416F));

        PartDefinition cube_r14 = gear.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(82, 73).addBox(-9.0F, -13.0F, -1.5F, 18.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -1.5708F));

        PartDefinition cube_r15 = gear.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(82, 73).addBox(-9.0F, -13.0F, -1.5F, 18.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 2.3562F));

        PartDefinition cube_r16 = gear.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(82, 36).addBox(-7.0F, -12.9F, -2.5F, 14.0F, 10.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(82, 36).addBox(-7.0F, -12.9F, -2.5F, 14.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 1.1781F));

        PartDefinition cube_r17 = gear.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(82, 36).addBox(-7.0F, -12.9F, -2.5F, 14.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 1.9635F));

        PartDefinition cube_r18 = gear.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(82, 36).addBox(-7.0F, -12.9F, -2.5F, 14.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -0.3927F));

        PartDefinition cube_r19 = gear.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(82, 36).addBox(-7.0F, -12.9F, -2.5F, 14.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -2.7489F));

        PartDefinition cube_r20 = gear.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(82, 36).addBox(-7.0F, -12.9F, -2.5F, 14.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, -1.1781F));

        PartDefinition tank = root_util.addOrReplaceChild("tank", CubeListBuilder.create().texOffs(106, 37).addBox(-16.0F, -4.0F, 0.0F, 32.0F, 4.0F, 32.0F, new CubeDeformation(0.0F))
                .texOffs(14, 53).addBox(-5.0F, -6.0F, 11.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 54).addBox(-3.0F, -9.0F, 13.0F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(82, 86).addBox(1.0F, 0.0F, 12.0F, 2.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(82, 86).addBox(-3.0F, 0.0F, 12.0F, 2.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(52, 4).addBox(-10.0F, 0.0F, 21.0F, 20.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(52, 4).addBox(-10.0F, 0.0F, 9.0F, 20.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -20.0F, 11.0F));

        PartDefinition cube_r21 = tank.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(38, 105).mirror().addBox(0.0F, -2.0F, -4.0F, 2.0F, 13.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 4.0F, 16.0F, -0.6109F, 0.0F, 0.0F));

        PartDefinition tank_single = tank.addOrReplaceChild("tank_single", CubeListBuilder.create().texOffs(216, 112).addBox(15.0F, -8.0F, -16.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 40).addBox(15.0F, -8.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 112).addBox(16.0F, -8.0F, -16.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 124).addBox(4.0F, -8.0F, -16.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 40).addBox(4.0F, -8.0F, -15.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 39).addBox(4.0F, -8.0F, -16.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(12, 40).mirror().addBox(-16.0F, -8.0F, -16.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(216, 124).mirror().addBox(-16.0F, -8.0F, -15.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(11, 39).mirror().addBox(-4.0F, -8.0F, -16.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(12, 28).addBox(-16.0F, -8.0F, -16.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 112).mirror().addBox(-15.0F, -8.0F, -16.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(11, 40).mirror().addBox(-16.0F, -8.0F, -4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 40).addBox(-16.0F, -8.0F, 16.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(228, 124).addBox(-16.0F, -8.0F, 15.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 39).mirror().addBox(-4.0F, -8.0F, 15.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(228, 112).mirror().addBox(-16.0F, -8.0F, 4.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 28).mirror().addBox(-15.0F, -8.0F, 4.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(11, 40).mirror().addBox(-16.0F, -8.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(216, 124).addBox(4.0F, -8.0F, 16.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 40).addBox(4.0F, -8.0F, 15.0F, 12.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 28).addBox(16.0F, -8.0F, 4.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, 28).addBox(15.0F, -8.0F, 4.0F, 0.0F, 8.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 40).addBox(15.0F, -8.0F, 4.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 39).addBox(4.0F, -8.0F, 15.0F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 0).addBox(-4.0F, -8.0F, -15.5F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 0).addBox(-4.0F, -8.0F, 15.5F, 8.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, -8).addBox(15.5F, -8.0F, -4.0F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, -8).addBox(-15.5F, -8.0F, -4.0F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 16.0F));

        PartDefinition tank_3 = tank.addOrReplaceChild("tank_3", CubeListBuilder.create().texOffs(12, 0).addBox(15.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).addBox(15.0F, -16.0F, -4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 84).addBox(16.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(12, 12).addBox(4.0F, -16.0F, -16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 96).addBox(4.0F, -16.0F, -15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).addBox(4.0F, -16.0F, -16.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(228, 96).addBox(-16.0F, -16.0F, -16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 12).addBox(-16.0F, -16.0F, -15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).mirror().addBox(-4.0F, -16.0F, -16.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(12, 0).addBox(-16.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 84).addBox(-15.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).mirror().addBox(-16.0F, -16.0F, -4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 12).addBox(-16.0F, -16.0F, 16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(228, 96).addBox(-16.0F, -16.0F, 15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).mirror().addBox(-4.0F, -16.0F, 15.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(228, 84).addBox(-16.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-15.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).mirror().addBox(-16.0F, -16.0F, 4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(216, 96).addBox(4.0F, -16.0F, 16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 12).addBox(4.0F, -16.0F, 15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(16.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(228, 84).addBox(15.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).addBox(15.0F, -16.0F, 4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).addBox(4.0F, -16.0F, 15.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-4.0F, -16.0F, -15.5F, 8.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-4.0F, -16.0F, 15.5F, 8.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(15.5F, -16.0F, -4.0F, 0.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(-15.5F, -16.0F, -4.0F, 0.0F, 16.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -16.0F, 16.0F));

        PartDefinition tank_4 = tank.addOrReplaceChild("tank_4", CubeListBuilder.create().texOffs(12, 0).addBox(15.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).addBox(15.0F, -16.0F, -4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 84).addBox(16.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(12, 12).addBox(4.0F, -16.0F, -16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 96).addBox(4.0F, -16.0F, -15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).addBox(4.0F, -16.0F, -16.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(228, 96).addBox(-16.0F, -16.0F, -16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 12).addBox(-16.0F, -16.0F, -15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).mirror().addBox(-4.0F, -16.0F, -16.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(12, 0).addBox(-16.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 84).addBox(-15.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).mirror().addBox(-16.0F, -16.0F, -4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 12).addBox(-16.0F, -16.0F, 16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(228, 96).addBox(-16.0F, -16.0F, 15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).mirror().addBox(-4.0F, -16.0F, 15.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(228, 84).addBox(-16.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).mirror().addBox(-15.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(11, 12).mirror().addBox(-16.0F, -16.0F, 4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(216, 96).addBox(4.0F, -16.0F, 16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 12).addBox(4.0F, -16.0F, 15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(16.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(228, 84).addBox(15.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).addBox(15.0F, -16.0F, 4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).addBox(4.0F, -16.0F, 15.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-4.0F, -16.0F, -15.5F, 8.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-4.0F, -16.0F, 15.5F, 8.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(15.5F, -16.0F, -4.0F, 0.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(-15.5F, -16.0F, -4.0F, 0.0F, 16.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -32.0F, 16.0F));

        PartDefinition tank_5 = tank.addOrReplaceChild("tank_5", CubeListBuilder.create().texOffs(12, 0).addBox(15.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).addBox(15.0F, -16.0F, -4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 84).addBox(16.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(12, 12).addBox(4.0F, -16.0F, -16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 96).addBox(4.0F, -16.0F, -15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).addBox(4.0F, -16.0F, -16.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(228, 96).addBox(-16.0F, -16.0F, -16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 12).addBox(-16.0F, -16.0F, -15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).mirror().addBox(-4.0F, -16.0F, -16.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(12, 0).addBox(-16.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 84).addBox(-15.0F, -16.0F, -16.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).mirror().addBox(-16.0F, -16.0F, -4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 12).addBox(-16.0F, -16.0F, 16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(228, 96).addBox(-16.0F, -16.0F, 15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).mirror().addBox(-4.0F, -16.0F, 15.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(228, 84).addBox(-16.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-15.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).mirror().addBox(-16.0F, -16.0F, 4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(216, 96).addBox(4.0F, -16.0F, 16.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 12).addBox(4.0F, -16.0F, 15.0F, 12.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(16.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(228, 84).addBox(15.0F, -16.0F, 4.0F, 0.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 12).addBox(15.0F, -16.0F, 4.0F, 1.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 11).addBox(4.0F, -16.0F, 15.0F, 0.0F, 16.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-4.0F, -16.0F, -15.5F, 8.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 16).addBox(-4.0F, -16.0F, 15.5F, 8.0F, 16.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(15.5F, -16.0F, -4.0F, 0.0F, 16.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(-15.5F, -16.0F, -4.0F, 0.0F, 16.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -48.0F, 16.0F));

        PartDefinition tank_bottom = tank.addOrReplaceChild("tank_bottom", CubeListBuilder.create().texOffs(12, 16).addBox(15.0F, -12.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 28).addBox(15.0F, -12.0F, -4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 100).addBox(16.0F, -12.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(12, 28).addBox(4.0F, -12.0F, -16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 112).addBox(4.0F, -12.0F, -15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 27).addBox(4.0F, -12.0F, -16.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(228, 112).addBox(-16.0F, -12.0F, -16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 28).addBox(-16.0F, -12.0F, -15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 27).mirror().addBox(-4.0F, -12.0F, -16.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(12, 16).addBox(-16.0F, -12.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 100).addBox(-15.0F, -12.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 28).mirror().addBox(-16.0F, -12.0F, -4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 28).addBox(-16.0F, -12.0F, 16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(228, 112).addBox(-16.0F, -12.0F, 15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 27).mirror().addBox(-4.0F, -12.0F, 15.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(228, 100).addBox(-16.0F, -12.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, 16).addBox(-15.0F, -12.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 28).mirror().addBox(-16.0F, -12.0F, 4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(216, 112).addBox(4.0F, -12.0F, 16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 28).addBox(4.0F, -12.0F, 15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(228, 100).mirror().addBox(16.0F, -12.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(228, 100).addBox(15.0F, -12.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 28).addBox(15.0F, -12.0F, 4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, 27).addBox(4.0F, -12.0F, 15.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 28).addBox(-4.0F, -12.0F, -15.5F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 28).addBox(-4.0F, -12.0F, 15.5F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 20).addBox(15.5F, -12.0F, -4.0F, 0.0F, 12.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 20).addBox(-15.5F, -12.0F, -4.0F, 0.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 16.0F));

        PartDefinition tank_cap = tank.addOrReplaceChild("tank_cap", CubeListBuilder.create().texOffs(127, 0).addBox(-16.0F, 4.0F, -16.0F, 32.0F, 4.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -84.0F, 16.0F));

        PartDefinition tank_top = tank_cap.addOrReplaceChild("tank_top", CubeListBuilder.create().texOffs(12, -12).addBox(15.0F, -8.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 0).addBox(15.0F, -8.0F, -4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 72).addBox(16.0F, -8.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(12, 0).addBox(4.0F, -8.0F, -16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(216, 84).addBox(4.0F, -8.0F, -15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, -1).addBox(4.0F, -8.0F, -16.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(228, 84).addBox(-16.0F, -8.0F, -16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-16.0F, -8.0F, -15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, -1).mirror().addBox(-4.0F, -8.0F, -16.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(12, -12).addBox(-16.0F, -8.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 72).mirror().addBox(-15.0F, -8.0F, -16.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(11, 0).mirror().addBox(-16.0F, -8.0F, -4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(0, 0).addBox(-16.0F, -8.0F, 16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(228, 84).addBox(-16.0F, -8.0F, 15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, -1).mirror().addBox(-4.0F, -8.0F, 15.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(228, 72).addBox(-16.0F, -8.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(0, -12).addBox(-15.0F, -8.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 0).mirror().addBox(-16.0F, -8.0F, 4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(216, 84).addBox(4.0F, -8.0F, 16.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(12, 0).addBox(4.0F, -8.0F, 15.0F, 12.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, -12).addBox(16.0F, -8.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(228, 72).addBox(15.0F, -8.0F, 4.0F, 0.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(11, 0).addBox(15.0F, -8.0F, 4.0F, 1.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(11, -1).addBox(4.0F, -8.0F, 15.0F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(-4.0F, -8.0F, -15.5F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 8).addBox(-4.0F, -8.0F, 15.5F, 8.0F, 12.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(36, 0).addBox(15.5F, -8.0F, -4.0F, 0.0F, 12.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(36, 0).addBox(-15.5F, -8.0F, -4.0F, 0.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 0.0F));

        PartDefinition alt = root.addOrReplaceChild("alt", CubeListBuilder.create().texOffs(0, 44).addBox(-10.0F, -30.0F, -3.0F, 20.0F, 29.0F, 20.0F, new CubeDeformation(0.0F))
                .texOffs(94, 28).addBox(-5.0F, -28.0F, -8.0F, 10.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(124, 28).addBox(5.0F, -30.0F, -6.0F, 10.0F, 12.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(124, 137).addBox(-15.0F, -30.0F, -6.0F, 10.0F, 12.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-13.0F, -53.0F, -7.0F, 26.0F, 23.0F, 21.0F, new CubeDeformation(0.0F))
                .texOffs(44, 93).addBox(-6.0F, -40.0F, -11.0F, 12.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(78, 93).addBox(-4.0F, -41.0F, -12.0F, 8.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 93).addBox(-17.0F, -57.0F, 1.0F, 13.0F, 19.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(94, 0).addBox(4.0F, -57.0F, 1.0F, 13.0F, 19.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r22 = alt.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(124, 114).addBox(-17.0F, -17.0F, -20.0F, 15.0F, 17.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(80, 44).addBox(-15.0F, -11.0F, -14.0F, 11.0F, 11.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 2.0F, 0.0F, 0.3491F, 0.0F));

        PartDefinition cube_r23 = alt.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 121).addBox(2.0F, -17.0F, -20.0F, 15.0F, 17.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(80, 79).addBox(4.0F, -11.0F, -14.0F, 11.0F, 11.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 2.0F, 0.0F, -0.3491F, 0.0F));

        PartDefinition cube_r24 = alt.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(84, 114).addBox(-6.0F, -5.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, -26.0F, 7.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition cube_r25 = alt.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(44, 114).addBox(-4.0F, -5.0F, -5.0F, 10.0F, 19.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0F, -26.0F, 7.0F, 0.0F, 0.0F, 0.3491F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

    @Override
    public void setupAnim(RepleteEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.animateWalk(RepleteAnimations.replete_walk, limbSwing, limbSwingAmount, 2f, 2.5f);
        if (entity.animateWalk) {
            this.animate(entity.idleAnimationState, RepleteAnimations.replete_walk, ageInTicks, 1f);
        } else {
            if (entity.countdown != 0) {
                this.animate(entity.idleAnimationState, RepleteAnimations.get_stick_bugged_lol, ageInTicks, 1f);
            } else if (entity.getFuel() > 0) {
                this.animate(entity.idleAnimationState, RepleteAnimations.replete_assembly, ageInTicks, 1f);
            } else {
                this.animate(entity.idleAnimationState, RepleteAnimations.replete_assembly, ageInTicks, 1f);
            }
        }

        this.animate(entity.sitDownAnimationState, RepleteAnimations.replete_sit,ageInTicks, 1.0f);
        this.animate(entity.sitPoseAnimationState, RepleteAnimations.replete_stay, ageInTicks, 1.0F);
        this.animate(entity.sitUpAnimationState, RepleteAnimations.replete_stand, ageInTicks, 1.0F);

        float g = entity.isInPonderScene ? 90 * Mth.PI / 180 : 0;
        root.yRot = entity.tailHandler.newBodyYRotRadians() + g;

        root_util.visible = !BionicsClientConfig.arachnophobia;
        root_alt.visible = BionicsClientConfig.arachnophobia;

        leg_l3.visible = !entity.isInPonderScene ? entity.getAssembly() >= 1 : entity.showleg3L;
        leg_r3.visible = !entity.isInPonderScene ? entity.getAssembly() >= 2 : entity.showleg3R;
        leg_l2.visible = !entity.isInPonderScene ? entity.getAssembly() >= 3 : entity.showleg2L;
        leg_r2.visible = !entity.isInPonderScene ? entity.getAssembly() >= 4 : entity.showleg2R;
        leg_l1.visible = !entity.isInPonderScene ? entity.getAssembly() >= 5 : entity.showleg1L;
        leg_r1.visible = !entity.isInPonderScene ? entity.getAssembly() >= 6 : entity.showleg1R;

        float lerpSpeed = 0.2f * BionicsMathUtil.adjustForFrameRate();

        z_l1 = Mth.approachDegrees(z_l1, (float) BionicsMathUtil.groundOffset(entity, entity.leg_l1, -1, 1) * -50 * Mth.PI / 180, lerpSpeed);
        y_l1 = Mth.approachDegrees(y_l1, (float) BionicsMathUtil.groundOffset(entity, entity.leg_l1, -1, 1) * 10 * Mth.PI / 180, lerpSpeed);
        z_r1 = Mth.approachDegrees(z_r1, (float) BionicsMathUtil.groundOffset(entity, entity.leg_r1, -1, 1) * 50 * Mth.PI / 180, lerpSpeed);
        y_r1 = Mth.approachDegrees(y_r1, (float) BionicsMathUtil.groundOffset(entity, entity.leg_r1, -1, 1) * -10 * Mth.PI / 180, lerpSpeed);

        z_l2 = Mth.approachDegrees(z_l2, (float) BionicsMathUtil.groundOffset(entity, entity.leg_l2, -1, 1) * -45 * Mth.PI / 180, lerpSpeed);
        y_l2 = Mth.approachDegrees(y_l2, (float) BionicsMathUtil.groundOffset(entity, entity.leg_l2, -1, 1) * 10 * Mth.PI / 180, lerpSpeed);
        z_r2 = Mth.approachDegrees(z_r2, (float) BionicsMathUtil.groundOffset(entity, entity.leg_r2, -1, 1) * 45 * Mth.PI / 180, lerpSpeed);
        y_r2 = Mth.approachDegrees(y_r2, (float) BionicsMathUtil.groundOffset(entity, entity.leg_r2, -1, 1) * -10 * Mth.PI / 180, lerpSpeed);

        x_l3 = Mth.approachDegrees(x_l3, (float) BionicsMathUtil.groundOffset(entity, entity.leg_l3, -1, 1) * 40 * Mth.PI / 180, lerpSpeed);
        x_r3 = Mth.approachDegrees(x_r3, (float) BionicsMathUtil.groundOffset(entity, entity.leg_r3, -1, 1) * 40 * Mth.PI / 180, lerpSpeed);

        y_l3 = Mth.approachDegrees(y_l3, (float) BionicsMathUtil.groundOffset(entity, entity.leg_l3, -1, 1) * -10 * Mth.PI / 180, lerpSpeed);
        y_r3 = Mth.approachDegrees(y_r3, (float) BionicsMathUtil.groundOffset(entity, entity.leg_r3, -1, 1) * 10 * Mth.PI / 180, lerpSpeed);

        leg_l1.zRot = z_l1;
        leg_l1.yRot = y_l1;
        leg_r1.zRot = z_r1;
        leg_r1.yRot = y_r1;

        leg_l2.zRot = z_l2;
        leg_l2.yRot = y_l2;
        leg_r2.zRot = z_r2;
        leg_r2.yRot = y_r2;

        leg_l3.xRot = x_l3;
        leg_r3.xRot = x_r3;

        leg_l3.yRot = y_l3;
        leg_r3.yRot = y_r3;

        float f = 1;
        if (BionicsMathUtil.groundOffset(entity, entity.leg_l1, -1, 1) < 0) {
            f = -3f;
        }
        x_l1 = Mth.approachDegrees(x_l1, (float) (Math.pow((BionicsMathUtil.groundOffset(entity, entity.leg_l1, -1, 1) * 4), 2)) * Mth.PI / 180 * f, lerpSpeed);
        leg_l1_c.zRot = x_l1;

        if (BionicsMathUtil.groundOffset(entity, entity.leg_r1, -1, 1) < 0) {
            f = -3f;
        } else {
            f = 1;
        }
        x_r1 = Mth.approachDegrees(x_r1, (float) (Math.pow((BionicsMathUtil.groundOffset(entity, entity.leg_r1, -1, 1) * 4), 2)) * Mth.PI / 180 * -f, lerpSpeed);
        leg_r1_c.zRot = x_r1;

        if (BionicsMathUtil.groundOffset(entity, entity.leg_l2, -1, 1) < 0) {
            f = -5;
        } else {
            f = 1;
        }
        x_l2 = Mth.approachDegrees(x_l2, (float) (Math.pow((BionicsMathUtil.groundOffset(entity, entity.leg_l2, -1, 1) * 3), 2)) * Mth.PI / 180 * f, lerpSpeed);
        leg_l2_c.zRot = x_l2;

        if (BionicsMathUtil.groundOffset(entity, entity.leg_r2, -1, 1) < 0) {
            f = -5;
        } else {
            f = 1;
        }
        x_r2 = Mth.approachDegrees(x_r2, (float) (Math.pow((BionicsMathUtil.groundOffset(entity, entity.leg_r2, -1, 1) * 3), 2)) * Mth.PI / 180 * -f, lerpSpeed);
        leg_r2_c.zRot = x_r2;

        if (BionicsMathUtil.groundOffset(entity, entity.leg_l3, -1, 1) < 0) {
            f = -1;
        } else {
            f = 1;
        }
        z_l3 = Mth.approachDegrees(z_l3, (float) (Math.pow((BionicsMathUtil.groundOffset(entity, entity.leg_l3, -1, 1) * 4), 2)) * Mth.PI / 180 * f, lerpSpeed);
        leg_l3_c.zRot = z_l3;

        if (BionicsMathUtil.groundOffset(entity, entity.leg_r3, -1, 1) < 0) {
            f = -1;
        } else {
            f = 1;
        }
        z_r3 = Mth.approachDegrees(z_r3, (float) (Math.pow((BionicsMathUtil.groundOffset(entity, entity.leg_r3, -1, 1) * 4), 2)) * Mth.PI / 180 * -f, lerpSpeed);
        leg_r3_c.zRot = z_r3;

        tank.visible = !entity.isInPonderScene ? entity.getAssembly() > 7 : entity.showTank;
        tank_single.visible = !entity.isInPonderScene ? entity.getAssembly() == 8 : entity.showTankSingle;
        tank_bottom.visible = !entity.isInPonderScene ? entity.getAssembly() >= 9 : entity.showTankBottom;
        tank_top.visible = !entity.isInPonderScene ? entity.getAssembly() >= 9 : entity.showTankTop;
        tank_3.visible = !entity.isInPonderScene ? entity.getAssembly() >= 10 : entity.showTank3;
        tank_4.visible = !entity.isInPonderScene ? entity.getAssembly() >= 11 : entity.showTank4;
        tank_5.visible = !entity.isInPonderScene ? entity.getAssembly() >= 12 : entity.showTank5;
        tank_cap.y = !entity.isInPonderScene ? (-(entity.getAssembly() * 16) + 108) : entity.ponderTankOffset;
        pump.visible = !entity.isInPonderScene ? entity.getAssembly() > 6 : entity.showPump;
        stand.visible = !entity.isInPonderScene ? entity.getAssembly() < 12 : !entity.showleg3R;

        tank.y = entity.getYOffs() * 16 - 20;

        dial_fuel.yRot = (float) entity.getFuel() / 25000 * (Mth.PI / 2) - Mth.PI / 2;
        dial_fluid.yRot = entity.getSynchedFluid().getAmount() / 160000f * (Mth.PI / 2) - Mth.PI / 2;
        gear.zRot = entity.getFuel() > 0 && entity.getAssembly() == 12? (AnimationTickHolder.getTicks() + AnimationTickHolder.getPartialTicks()) / 100 : 0;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
    @Override
    public ModelPart root() {
        return root;
    }
}
