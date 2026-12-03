package net.dshbwlto.createbionics.Util;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class BionicsMathUtil {

    private static int ticks;
    private static int pausedTicks;

    public static void tick() {
        if (!Minecraft.getInstance()
                .isPaused()) {
            ticks = (ticks + 1) % 1_728_000; // wrap around every 24 hours so we maintain enough floating point precision
        } else {
            pausedTicks = (pausedTicks + 1) % 1_728_000;
        }
    }

    public static float adjustForFrameRate() {
        int frameRate = Minecraft.getInstance().getFps();
        return frameRate / 60f;
    }

    public static float getPartialTicks() {
        Minecraft mc = Minecraft.getInstance();
        return mc.getTimer().getGameTimeDeltaPartialTick(false);
    }

    public static int getTicks() {
        return ticks;
    }

    public static float getTicksAndPartialTicks() {
        return getTicks() + getPartialTicks();
    }

    public static boolean isGamePaused() {
        Minecraft mc = Minecraft.getInstance();
        return mc.isPaused();
    }

    public static float forwardWalkAmount(Vec3 movementVec, float lookDirection) {
        float f = lookDirection * Mth.PI / 180;
        float f2 =  (float) movementVec.yRot(f).subtract(new Vec3(0, lookDirection, 0)).z;
        return f2 < 0 ? 0 : f2;
    }
    public static float backwardWalkAmount(Vec3 movementVec, float lookDirection) {
        float f = lookDirection * Mth.PI / 180;
        float f2 =  (float) -movementVec.yRot(f).subtract(new Vec3(0, lookDirection, 0)).z;
        return f2 < 0 ? 0 : f2;
    }
    public static float leftWalkAmount(Vec3 movementVec, float lookDirection) {
        float f = lookDirection * Mth.PI / 180;
        float f2 =  (float) movementVec.yRot(f).subtract(new Vec3(0, lookDirection, 0)).x;
        return f2 < 0 ? 0 : f2;
    }
    public static float rightWalkAmount(Vec3 movementVec, float lookDirection) {
        float f = lookDirection * Mth.PI / 180;
        float f2 = (float) -movementVec.yRot(f).subtract(new Vec3(0, lookDirection, 0)).x;
        return f2 < 0 ? 0 : f2;
    }
    public static float upMoveAmount(Vec3 movementVec) {
        float f2 = (float) -movementVec.y;
        return f2 < 0 ? 0 : f2;
    }
    public static float downMoveAmount(Vec3 movementVec) {
        float f2 = (float) movementVec.y;
        return f2 < 0 ? 0 : f2;
    }

    public static double groundOffset(Entity parent, Entity part, float clamp_min, float clamp_max) {
        double d = parent.level().getBlockFloorHeight(targetPos(parent, part).above()) + legOffset(parent, part) - referenceOffset(parent, part);
        if (d > 2) {
            d = 2;
        } else if (d < -2) {
            d = -2;
        }
        return Mth.clamp(d, clamp_min, clamp_max);
    }

    public static double referenceOffset(Entity parent, Entity part) {
        return parent.level().getBlockFloorHeight(referencePos(parent, part).above());
    }

    public static BlockPos targetPos(Entity parent, Entity part) {
        BlockPos pos = part.blockPosition();
        if (parent.level().getBlockFloorHeight(pos) < 0) {
            pos = pos.below();
        } else if (parent.level().getBlockFloorHeight(pos) >= 1) {
            pos = pos.above();
        }
        return pos.below();
    }

    public static int legOffset(Entity parent, Entity part) {
        BlockPos pos = part.blockPosition();
        int i = 0;
        if (parent.level().getBlockFloorHeight(pos) < 0) {
            i -= 1;
        } else if (parent.level().getBlockFloorHeight(pos) >= 1) {
            i += 1;
        }
        return i;
    }

    public static BlockPos referencePos(Entity parent, Entity part) {
        BlockPos pos = parent.mainSupportingBlockPos.orElse(parent.blockPosition());
        if (parent.level().getBlockFloorHeight(pos) < 0) {
            pos = pos.below();
        } else if (parent.level().getBlockFloorHeight(pos) >= 1) {
            pos = pos.above();
        }
        return pos.below();
    }

    public static String ticksToMinutes(int ticks) {
        int second;
        int minute;
        int hour;
        second = ticks / 40;
        minute = second / 60;
        second -= minute * 60;
        hour = minute / 60;
        minute -= hour * 60;

        String x = second < 10 ? "0" : "";
        String y = minute < 10 ? "0" : "";
        String z = hour < 10 ? "0" : "";

        String h = hour == 0 ? "" : z + hour + ":";
        String m = minute == 0 && hour == 0 ? "" : y + minute + ":";
        String s = second == 0 && minute == 0 ? "" : x + second;

        return ticks == 0 ? "0:00" : h +  m + s;
    }
}
