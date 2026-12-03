package net.dshbwlto.createbionics.entity.api.tail;

import net.dshbwlto.createbionics.Util.BionicsMathUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class AbstractTailHandler {

    public Entity entity;
    public int length;

    public float lerpSpeed;
    public float ySwing = 0;
    public float xSwing = 0;

    public boolean turning_y;
    public float yRot0 = 0;
    public float yRot = 0;
    public float yDir0 = 0;
    public float yMomentum = 0;
    public float yHeadRot = 0;

    public boolean turning_x;
    public float xRot0 = 0;
    public float xRot = 0;
    public float xDir0 = 0;
    public float xMomentum = 0;

    public float[] tailYRots = new float[100];
    public float[] tailXRots = new float[100];

    public AbstractTailHandler(Entity entity, int length, float lerpSpeed, float tailWaveSpeed, float tailWaveAmount) {
        this.entity = entity;
        this.length = length;
        this.lerpSpeed = lerpSpeed;

    }

    public void tailTick(float yBodyRot, float xBodyRot) {
        turning_y = yRot0 != yBodyRot;
        yDir0 = yBodyRot - yRot0 > 0 ? 1 : yBodyRot - yRot0 < 0 ? -1 : 0;
        yRot0 = yBodyRot;

        turning_x = xRot0 != xBodyRot;
        xDir0 = xBodyRot - xRot0 > 0 ? 1 : -1;
        xRot0 = xBodyRot;
    }

    public float newBodyYRot() {
        float x = -entity.getPreciseBodyRotation(BionicsMathUtil.getPartialTicks());
        if (!BionicsMathUtil.isGamePaused()) {
            yMomentum = Mth.approach(yMomentum, yDir0, 0.002f);
            float y;
            if (entity.hasControllingPassenger()) {
                y = entity.getFirstPassenger().getYHeadRot();
            } else {
                y = entity.getPreciseBodyRotation(BionicsMathUtil.getPartialTicks());
            }
            yRot = Mth.rotLerp(0.02f, yRot, y);
        }
        yHeadRot = Mth.rotLerp(0.05f, yHeadRot, (yRot0 - yRot));
        if (yHeadRot > 180) {
            yHeadRot -= 360;
        }
        if (yHeadRot < -180) {
            yHeadRot += 360;
        }
        return x + yRot;
    }
    public float newBodyYRotRadians() {
        return newBodyYRot() * ((float)Math.PI / 180F);
    }

    public float newBodyXRot() {
        if (!BionicsMathUtil.isGamePaused()) {
            int i = turning_x ? (xDir0 > 1 ? 1 : -1) : 0;
            if (this.xMomentum <= 0.01 / BionicsMathUtil.adjustForFrameRate() * lerpSpeed && this.xMomentum >= -0.01 * lerpSpeed) {
                this.xMomentum += i * 0.001f / BionicsMathUtil.adjustForFrameRate();
            }
            xRot = Mth.rotLerp(0.01f / BionicsMathUtil.adjustForFrameRate(), xRot, entity.getXRot());
        }
        return xRot;
    }

    public float newBodyXRotRadians() {
        return newBodyXRot() * ((float)Math.PI / 180F);
    }

    public float tailYRot(int index) {
        if (!BionicsMathUtil.isGamePaused()) {
            tailYRots[index] = Mth.rotLerp(((float) index) * 0.06f / BionicsMathUtil.adjustForFrameRate(), tailYRots[index], index == 1 ? yRot : tailYRots[index - 1]);
        }
        float f = 0;
        if (BionicsMathUtil.leftWalkAmount(entity.getDeltaMovement(), yRot) > 0) {
            f = -BionicsMathUtil.leftWalkAmount(entity.getDeltaMovement(), yRot);
        } else if (BionicsMathUtil.rightWalkAmount(entity.getDeltaMovement(), yRot) > 0) {
            f = BionicsMathUtil.rightWalkAmount(entity.getDeltaMovement(), yRot);
        }
        ySwing = Mth.lerp((1f/index) * 0.01f, ySwing, f * 100);
        ySwing = Mth.clamp(ySwing, -30 * (1f / index), 30 * (1f / index));
        return (-yRot + tailYRots[index] + ySwing);
    }
    public float tailYRotRadians(int index) {
        return tailYRot(index) * ((float)Math.PI / 180F);
    }

    public float tailXRot(int index) {
        if (!BionicsMathUtil.isGamePaused()) {
            tailXRots[index] = Mth.rotLerp(((float) index) * 0.05f / BionicsMathUtil.adjustForFrameRate(), tailXRots[index], index == 1 ? xRot : tailXRots[index - 1]);
        }
        if (BionicsMathUtil.upMoveAmount(entity.getDeltaMovement()) > 0.1) {
            xSwing = Mth.lerp(0.01f / index, xSwing, 20f / index);
        } else if (BionicsMathUtil.downMoveAmount(entity.getDeltaMovement()) > 0.1) {
            xSwing = Mth.lerp(0.01f / index, xSwing, -20f / index);
        } else {
            xSwing = Mth.lerp(0.01f / index, xSwing, 0);
        }
        return (-xRot + tailXRots[index] + xSwing);
    }
    public float tailXRotRadians(int index) {
        return tailXRot(index) * ((float)Math.PI / 180F);
    }

    public float cumulativeYRot(int index) {
        float y = 0;
        for (int i = 1; i < index + 1; i++) {
            y += tailYRots[i];
            y += ySwing;
            if (i != 1) {
                y -= yRot;
            }
        }
        return y ;
    }
    public float cumulativeXRot(int index) {
        float x = 0;
        for (int i = 1; i < index + 1; i++) {
            x += tailXRots[i];
            x += xSwing;
            if (i != 1) {
                x -= xRot;
            }
        }
        return x;
    }
    public float getTailSwing(int i) {
        return 0;
    }
}
