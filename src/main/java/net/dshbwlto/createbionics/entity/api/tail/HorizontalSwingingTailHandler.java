package net.dshbwlto.createbionics.entity.api.tail;

import net.dshbwlto.createbionics.Util.BionicsMathUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class HorizontalSwingingTailHandler extends AbstractTailHandler {

    float speed;
    float amount;

    public float[] tailSwingYRots = new float[100];

    public HorizontalSwingingTailHandler(Entity entity, int length, float lerpSpeed, float tailWaveSpeed, float tailWaveAmount) {
        super(entity, length, tailWaveSpeed, tailWaveAmount, lerpSpeed);
        this.speed = tailWaveSpeed;
        this.amount = tailWaveAmount;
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
        return super.cumulativeXRot(index);
    }

    @Override
    public float getTailSwing(int i) {
        return Mth.sin((BionicsMathUtil.getTicksAndPartialTicks() * speed / 10) - i) * amount;
    }

    @Override
    public float tailYRot(int index) {
        tailSwingYRots[index] = (-xRot + tailXRots[index]) + getTailSwing(index);
        return super.tailYRot(index) + getTailSwing(index);
    }
}
