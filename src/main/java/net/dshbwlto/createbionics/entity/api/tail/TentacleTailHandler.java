package net.dshbwlto.createbionics.entity.api.tail;

import net.dshbwlto.createbionics.Util.BionicsMathUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class TentacleTailHandler extends AbstractTailHandler {

    float speed;
    float amount;
    float randomX;
    float randomY;

    public float[] tailSwingYRots = new float[100];
    public float[] tailSwingXRots = new float[100];

    public TentacleTailHandler(Entity entity, int length, float lerpSpeed, float tailWaveSpeed, float tailWaveAmount, float randomX, float randomY) {
        super(entity, length, tailWaveSpeed, tailWaveAmount, lerpSpeed);
        this.speed = tailWaveSpeed;
        this.amount = tailWaveAmount;
        this.randomX = randomX;
        this.randomY = randomY;
    }

    public float getXTailSwing(int i) {
        return Mth.sin((BionicsMathUtil.getTicksAndPartialTicks() / 8 - i + randomX * randomY) * speed) * amount;
    }

    public float getYTailSwing(int i) {
        return Mth.sin((BionicsMathUtil.getTicksAndPartialTicks() / 8 - i + Mth.PI / 2 + randomY * randomX) * speed) * amount;
    }

    @Override
    public float cumulativeYRot(int index) {
        float y = 0;
        for (int i = 1; i < index; i++) {
            y += tailSwingYRots[i];
        }
        return super.cumulativeYRot(index) + y;
    }
    @Override
    public float cumulativeXRot(int index) {
        float x = 0;
        for (int i = 1; i < index; i++) {
            x += tailSwingXRots[i];
        }
        return super.cumulativeXRot(index) + x;
    }

    @Override
    public float tailYRot(int index) {
        tailSwingYRots[index] = (-xRot + tailXRots[index]) + getYTailSwing(index);
        return super.tailYRot(index) + getYTailSwing(index);
    }
    @Override
    public float tailXRot(int index) {
        tailSwingXRots[index] = (-xRot + tailXRots[index]) + getXTailSwing(index);
        return super.tailXRot(index) + getXTailSwing(index);
    }
}
