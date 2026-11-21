package net.dshbwlto.createbionics.Util;

import com.ibm.icu.impl.Pair;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.render.CachedBuffers;
import net.dshbwlto.createbionics.CreateBionics;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class BionicsPartialModels {
    public static final PartialModel
            OXHAULER_FIRE = part("oxhauler_fire"),
            OXHAULER_SOUL_FIRE = part("oxhauler_soul_fire"),

    WHISTLE_BASE_MIDDLE_LARGE0 = part("whistle_base_middle_large0"),
            WHISTLE_BASE_MIDDLE_LARGE1 = part("whistle_base_middle_large1"),
            WHISTLE_BASE_MIDDLE_LARGE2 = part("whistle_base_middle_large2"),
            WHISTLE_BASE_MIDDLE_LARGE3 = part("whistle_base_middle_large3"),
            WHISTLE_BASE_MIDDLE_LARGE4 = part("whistle_base_middle_large4"),

    WHISTLE_BASE_MIDDLE_MEDIUM0 = part("whistle_base_middle_medium0"),
            WHISTLE_BASE_MIDDLE_MEDIUM1 = part("whistle_base_middle_medium1"),
            WHISTLE_BASE_MIDDLE_MEDIUM2 = part("whistle_base_middle_medium2"),
            WHISTLE_BASE_MIDDLE_MEDIUM3 = part("whistle_base_middle_medium3"),
            WHISTLE_BASE_MIDDLE_MEDIUM4 = part("whistle_base_middle_medium4"),

    WHISTLE_BASE_MIDDLE_SMALL0 = part("whistle_base_middle_small0"),
            WHISTLE_BASE_MIDDLE_SMALL1 = part("whistle_base_middle_small1"),
            WHISTLE_BASE_MIDDLE_SMALL2 = part("whistle_base_middle_small2"),
            WHISTLE_BASE_MIDDLE_SMALL3 = part("whistle_base_middle_small3"),
            WHISTLE_BASE_MIDDLE_SMALL4 = part("whistle_base_middle_small4"),

    WHISTLE_BASE_SIDE_LARGE0 = part("whistle_base_side_large0"),
            WHISTLE_BASE_SIDE_LARGE1 = part("whistle_base_side_large1"),
            WHISTLE_BASE_SIDE_LARGE2 = part("whistle_base_side_large2"),
            WHISTLE_BASE_SIDE_LARGE3 = part("whistle_base_side_large3"),
            WHISTLE_BASE_SIDE_LARGE4 = part("whistle_base_side_large4"),

    WHISTLE_BASE_SIDE_MEDIUM0 = part("whistle_base_side_medium0"),
            WHISTLE_BASE_SIDE_MEDIUM1 = part("whistle_base_side_medium1"),
            WHISTLE_BASE_SIDE_MEDIUM2 = part("whistle_base_side_medium2"),
            WHISTLE_BASE_SIDE_MEDIUM3 = part("whistle_base_side_medium3"),
            WHISTLE_BASE_SIDE_MEDIUM4 = part("whistle_base_side_medium4"),

    WHISTLE_BASE_SIDE_SMALL0 = part("whistle_base_side_small0"),
            WHISTLE_BASE_SIDE_SMALL1 = part("whistle_base_side_small1"),
            WHISTLE_BASE_SIDE_SMALL2 = part("whistle_base_side_small2"),
            WHISTLE_BASE_SIDE_SMALL3 = part("whistle_base_side_small3"),
            WHISTLE_BASE_SIDE_SMALL4 = part("whistle_base_side_small4"),

    WHISTLE_EXTENSION_LARGE0 = part("whistle_extension_large0"),
            WHISTLE_EXTENSION_LARGE1 = part("whistle_extension_large1"),
            WHISTLE_EXTENSION_LARGE2 = part("whistle_extension_large2"),
            WHISTLE_EXTENSION_LARGE3 = part("whistle_extension_large3"),
            WHISTLE_EXTENSION_LARGE4 = part("whistle_extension_large4"),

    WHISTLE_EXTENSION_MEDIUM0 = part("whistle_extension_medium0"),
            WHISTLE_EXTENSION_MEDIUM1 = part("whistle_extension_medium1"),
            WHISTLE_EXTENSION_MEDIUM2 = part("whistle_extension_medium2"),
            WHISTLE_EXTENSION_MEDIUM3 = part("whistle_extension_medium3"),
            WHISTLE_EXTENSION_MEDIUM4 = part("whistle_extension_medium4"),

    WHISTLE_EXTENSION_SMALL0 = part("whistle_extension_small0"),
            WHISTLE_EXTENSION_SMALL1 = part("whistle_extension_small1"),
            WHISTLE_EXTENSION_SMALL2 = part("whistle_extension_small2"),
            WHISTLE_EXTENSION_SMALL3 = part("whistle_extension_small3"),
            WHISTLE_EXTENSION_SMALL4 = part("whistle_extension_small4"),

    WHISTLE_END_LARGE0 = part("whistle_end_large0"),
            WHISTLE_END_LARGE1 = part("whistle_end_large1"),
            WHISTLE_END_LARGE2 = part("whistle_end_large2"),
            WHISTLE_END_LARGE3 = part("whistle_end_large3"),
            WHISTLE_END_LARGE4 = part("whistle_end_large4"),

    WHISTLE_END_MEDIUM0 = part("whistle_end_medium0"),
            WHISTLE_END_MEDIUM1 = part("whistle_end_medium1"),
            WHISTLE_END_MEDIUM2 = part("whistle_end_medium2"),
            WHISTLE_END_MEDIUM3 = part("whistle_end_medium3"),
            WHISTLE_END_MEDIUM4 = part("whistle_end_medium4"),

    WHISTLE_END_SMALL0 = part("whistle_end_small0"),
            WHISTLE_END_SMALL1 = part("whistle_end_small1"),
            WHISTLE_END_SMALL2 = part("whistle_end_small2"),
            WHISTLE_END_SMALL3 = part("whistle_end_small3"),
            WHISTLE_END_SMALL4 = part("whistle_end_small4"),

    WHISTLE_FACE_MIDDLE_LARGE0 = part("whistle_face_middle_large0"),
            WHISTLE_FACE_MIDDLE_LARGE1 = part("whistle_face_middle_large1"),
            WHISTLE_FACE_MIDDLE_LARGE2 = part("whistle_face_middle_large2"),
            WHISTLE_FACE_MIDDLE_LARGE3 = part("whistle_face_middle_large3"),
            WHISTLE_FACE_MIDDLE_LARGE4 = part("whistle_face_middle_large4"),

    WHISTLE_FACE_MIDDLE_MEDIUM0 = part("whistle_face_middle_medium0"),
            WHISTLE_FACE_MIDDLE_MEDIUM1 = part("whistle_face_middle_medium1"),
            WHISTLE_FACE_MIDDLE_MEDIUM2 = part("whistle_face_middle_medium2"),
            WHISTLE_FACE_MIDDLE_MEDIUM3 = part("whistle_face_middle_medium3"),
            WHISTLE_FACE_MIDDLE_MEDIUM4 = part("whistle_face_middle_medium4"),

    WHISTLE_FACE_MIDDLE_SMALL0 = part("whistle_face_middle_small0"),
            WHISTLE_FACE_MIDDLE_SMALL1 = part("whistle_face_middle_small1"),
            WHISTLE_FACE_MIDDLE_SMALL2 = part("whistle_face_middle_small2"),
            WHISTLE_FACE_MIDDLE_SMALL3 = part("whistle_face_middle_small3"),
            WHISTLE_FACE_MIDDLE_SMALL4 = part("whistle_face_middle_small4"),

    WHISTLE_FACE_SIDE_LARGE0 = part("whistle_face_side_large0"),
            WHISTLE_FACE_SIDE_LARGE1 = part("whistle_face_side_large1"),
            WHISTLE_FACE_SIDE_LARGE2 = part("whistle_face_side_large2"),
            WHISTLE_FACE_SIDE_LARGE3 = part("whistle_face_side_large3"),
            WHISTLE_FACE_SIDE_LARGE4 = part("whistle_face_side_large4"),

    WHISTLE_FACE_SIDE_MEDIUM0 = part("whistle_face_side_medium0"),
            WHISTLE_FACE_SIDE_MEDIUM1 = part("whistle_face_side_medium1"),
            WHISTLE_FACE_SIDE_MEDIUM2 = part("whistle_face_side_medium2"),
            WHISTLE_FACE_SIDE_MEDIUM3 = part("whistle_face_side_medium3"),
            WHISTLE_FACE_SIDE_MEDIUM4 = part("whistle_face_side_medium4"),

    WHISTLE_FACE_SIDE_SMALL0 = part("whistle_face_side_small0"),
            WHISTLE_FACE_SIDE_SMALL1 = part("whistle_face_side_small1"),
            WHISTLE_FACE_SIDE_SMALL2 = part("whistle_face_side_small2"),
            WHISTLE_FACE_SIDE_SMALL3 = part("whistle_face_side_small3"),
            WHISTLE_FACE_SIDE_SMALL4 = part("whistle_face_side_small4"),

    DEBUG_ARROW = part("debug_arrow"),
            DEBUG_CUBE = part("debug_cube"),

    BODY_0 = part("anole_item_0"),
            BODY_1 = part("anole_item_1"),
            BODY_2 = part("anole_item_2"),
            BODY_3 = part("anole_item_3"),
            BODY_4 = part("anole_item_4"),
            BODY_5 = part("anole_item_5"),
            BODY_6 = part("anole_item_6"),
            BODY_7 = part("anole_item_7"),

    MARKING_1 = part("anole_marking_1"),
            MARKING_2 = part("anole_marking_2"),
            MARKING_3 = part("anole_marking_3"),

    CHEST_0 = part("anole_item_chest_0"),
            CHEST_1 = part("anole_item_chest_1"),
            CHEST_2 = part("anole_item_chest_2"),
            CHEST_3 = part("anole_item_chest_3"),
            CHEST_4 = part("anole_item_chest_4"),
            CHEST_5 = part("anole_item_chest_5"),
            CHEST_6 = part("anole_item_chest_6"),
            CHEST_7 = part("anole_item_chest_7"),

    CHEST_MARKING_0 = part("anole_marking_chest_0"),
            CHEST_MARKING_1 = part("anole_marking_chest_1"),
            CHEST_MARKING_2 = part("anole_marking_chest_2"),
            CHEST_MARKING_3 = part("anole_marking_chest_3"),

    NECK_0 = part("anole_item_neck_0"),
            NECK_1 = part("anole_item_neck_1"),
            NECK_2 = part("anole_item_neck_2"),
            NECK_3 = part("anole_item_neck_3"),
            NECK_4 = part("anole_item_neck_4"),
            NECK_5 = part("anole_item_neck_5"),
            NECK_6 = part("anole_item_neck_6"),
            NECK_7 = part("anole_item_neck_7"),

    HEAD_0 = part("anole_item_head_0"),
            HEAD_1 = part("anole_item_head_1"),
            HEAD_2 = part("anole_item_head_2"),
            HEAD_3 = part("anole_item_head_3"),
            HEAD_4 = part("anole_item_head_4"),
            HEAD_5 = part("anole_item_head_5"),
            HEAD_6 = part("anole_item_head_6"),
            HEAD_7 = part("anole_item_head_7"),

    HAT_0 = part("anole_item_hat_0"),
            HAT_1 = part("anole_item_hat_1"),
            HAT_2 = part("anole_item_hat_2"),
            HAT_3 = part("anole_item_hat_3"),
            HAT_4 = part("anole_item_hat_4"),
            HAT_5 = part("anole_item_hat_5"),
            HAT_6 = part("anole_item_hat_6"),
            HAT_7 = part("anole_item_hat_7"),
            HAT_8 = part("anole_item_hat_8"),
            HAT_9 = part("anole_item_hat_9"),

    HEAD_MARKING_0 = part("anole_marking_head_0"),
            HEAD_MARKING_1 = part("anole_marking_head_1"),
            HEAD_MARKING_2 = part("anole_marking_head_2"),
            HEAD_MARKING_3 = part("anole_marking_head_3"),

    TAIL1_0 = part("anole_item_tail1_0"),
            TAIL1_1 = part("anole_item_tail1_1"),
            TAIL1_2 = part("anole_item_tail1_2"),
            TAIL1_3 = part("anole_item_tail1_3"),
            TAIL1_4 = part("anole_item_tail1_4"),
            TAIL1_5 = part("anole_item_tail1_5"),
            TAIL1_6 = part("anole_item_tail1_6"),
            TAIL1_7 = part("anole_item_tail1_7"),

    TAIL1_MARKING_0 = part("anole_marking_tail1_0"),
            TAIL1_MARKING_1 = part("anole_marking_tail1_1"),
            TAIL1_MARKING_2 = part("anole_marking_tail1_2"),
            TAIL1_MARKING_3 = part("anole_marking_tail1_3"),

    TAIL2_0 = part("anole_item_tail2_0"),
            TAIL2_1 = part("anole_item_tail2_1"),
            TAIL2_2 = part("anole_item_tail2_2"),
            TAIL2_3 = part("anole_item_tail2_3"),
            TAIL2_4 = part("anole_item_tail2_4"),
            TAIL2_5 = part("anole_item_tail2_5"),
            TAIL2_6 = part("anole_item_tail2_6"),
            TAIL2_7 = part("anole_item_tail2_7"),

    TAIL2_MARKING_0 = part("anole_marking_tail2_0"),
            TAIL2_MARKING_1 = part("anole_marking_tail2_1"),
            TAIL2_MARKING_2 = part("anole_marking_tail2_2"),
            TAIL2_MARKING_3 = part("anole_marking_tail2_3"),

    SEEKER_ITEM_0 = part("seeker_item_0"),
            SEEKER_ITEM_1 = part("seeker_item_1"),
            SEEKER_ITEM_2 = part("seeker_item_2"),

    SEEKER_PICKAXE_0 = part("seeker_pickaxe_item_0"),
            SEEKER_PICKAXE_1 = part("seeker_pickaxe_item_1"),
            SEEKER_PICKAXE_2 = part("seeker_pickaxe_item_2"),

    MATCHBOX_ITEM_0 = part("matchbox_item_0"),
            MATCHBOX_ITEM_1 = part("matchbox_item_1"),
            MATCHBOX_ITEM_2 = part("matchbox_item_2"),

    MATCHBOX_ITEM_GLOW_1 = part("matchbox_item_glow1"),
            MATCHBOX_GLOW_ITEM_2 = part("matchbox_item_glow2"),
            MATCHBOX_GLOW_ITEM_3 = part("matchbox_item_glow3"),

    MATCHBOX_PREVIEW_TORCH = part("matchbox_preview_torch"),

    DEPTH_BELL_CAP_1 = block("depth_bell/cap_1"),
            DEPTH_BELL_CAP_2 = block("depth_bell/cap_2"),
            DEPTH_BELL_CAP_3 = block("depth_bell/cap_3"),
            DEPTH_BELL_CAP_4 = block("depth_bell/cap_4"),
            DEPTH_BELL_CAP_5 = block("depth_bell/cap_5"),

    DEPTH_BELL_EXTENSION_1 = block("depth_bell/extension_1"),
            DEPTH_BELL_EXTENSION_2 = block("depth_bell/extension_2"),
            DEPTH_BELL_EXTENSION_3 = block("depth_bell/extension_3"),
            DEPTH_BELL_EXTENSION_4 = block("depth_bell/extension_4"),
            DEPTH_BELL_EXTENSION_5 = block("depth_bell/extension_5"),

    HEADSET = part("headset"),
            HEADSET_GLASS = part("headset_glass"),

    REPLETE_BODY = PartialModel.of(CreateBionics.asResource("item/replete_body_item")),
            REPLETE_REAR = PartialModel.of(CreateBionics.asResource("item/replete_body_item_rear")),
            REPLETE_CARAPACE_FRONT_L = PartialModel.of(CreateBionics.asResource("item/replete_body_item_carapace_front_l")),
            REPLETE_CARAPACE_FRONT_R = PartialModel.of(CreateBionics.asResource("item/replete_body_item_carapace_front_r")),
            REPLETE_CARAPACE_REAR_L = PartialModel.of(CreateBionics.asResource("item/replete_body_item_carapace_rear_l")),
            REPLETE_CARAPACE_REAR_R = PartialModel.of(CreateBionics.asResource("item/replete_body_item_carapace_rear_r")),
            REPLETE_JOINTS = PartialModel.of(CreateBionics.asResource("item/replete_body_joints"));

    private static PartialModel part(String path) {
        return PartialModel.of(CreateBionics.asResource("item/" + path));
    }

    private static PartialModel block(String path) {
        return PartialModel.of(CreateBionics.asResource("block/" + path));
    }

    public static PartialModel depthBellCap(int size) {
        return block("depth_bell/cap_" + size);
    }
    public static PartialModel depthBellExtension(int size) {
        return block("depth_bell/extension_" + size);
    }

    public static PartialModel whistleBase(boolean middle, int size, int variant, boolean glow) {
        String x = middle ? "middle_" : "side_";
        String y = size == 1 ? "small" : size == 2 ? "medium" : "large";
        if (variant >= 10) {
            variant -= 10;
        }
        int z = glow ? 4 : variant;
        return part("whistle_base_" + x + y + z);
    }

    public static PartialModel whistleFace(boolean middle, int size, int variant, boolean glow) {
        String x = middle ? "middle_" : "side_";
        String y = size == 1 ? "small" : size == 2 ? "medium" : "large";
        if (variant >= 10) {
            variant -= 10;
        }
        int z = glow ? 4 : variant;
        return part("whistle_face_" + x + y + z);
    }

    public static PartialModel whistleExtension(int size, int variant, boolean glow) {
        String x = size == 1 ? "small" : size == 2 ? "medium" : "large";
        if (variant >= 10) {
            variant -= 10;
        }
        int y = glow ? 4 : variant;
        return part("whistle_extension_" + x + y);
    }

    public static PartialModel whistleEnd(int size, int variant, boolean glow) {
        String x = size == 1 ? "small" : size == 2 ? "medium" : "large";
        if (variant >= 10) {
            variant -= 10;
        }
        int y = glow ? 4 : variant;
        return part("whistle_end_" + x + y);
    }

    public static void renderWhistle(boolean middle, int variant, int size, int length, boolean glow, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        CachedBuffers.partial(whistleBase(middle, size, variant, glow), Blocks.COBBLESTONE.defaultBlockState())
                .rotate(Direction.Axis.X, Mth.PI)
                .translate(-1, -1, 0)
                .light(packedLight)
                .renderInto(poseStack, buffer.getBuffer(RenderType.cutout()));

        CachedBuffers.partial(whistleFace(middle, size, variant, glow), Blocks.COBBLESTONE.defaultBlockState())
                .rotate(Direction.Axis.X, Mth.PI)
                .translate(-1, -1, 0)
                .light(packedLight)
                .renderInto(poseStack, buffer.getBuffer(RenderType.cutout()));

        CachedBuffers.partial(whistleEnd(size, variant, glow), Blocks.COBBLESTONE.defaultBlockState())
                .rotate(Direction.Axis.X, Mth.PI)
                .translate(-1, length / 2f, 0)
                .light(packedLight)
                .renderInto(poseStack, buffer.getBuffer(RenderType.cutout()));

        for (int i = 0; i < length; i++) {
            CachedBuffers.partial(whistleExtension(size, variant, glow), Blocks.COBBLESTONE.defaultBlockState())
                    .rotate(Direction.Axis.X, Mth.PI)
                    .translate(-1, i / 2f, 0)
                    .light(packedLight)
                    .renderInto(poseStack, buffer.getBuffer(RenderType.cutout()));
        }
    }

    public static void renderWhistleGroup(boolean middle, int variant, int size, int length, boolean glow, int amount, float separation, float rotation1, float rotation2, boolean slopeForward,
                                          PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        int t = slopeForward ? 1 : -1;
        poseStack.mulPose(Axis.ZN.rotationDegrees(rotation1));
        for (int i = 0; i < amount; i++) {
            poseStack.translate(0, 0, separation);
            poseStack.mulPose(Axis.ZN.rotationDegrees(rotation2));
            renderWhistle(middle, variant, size, length + (t * i), glow, poseStack, buffer, packedLight);
        }
    }

    public static void init() {
    }
}
