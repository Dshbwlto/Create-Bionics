package net.dshbwlto.createbionics.entity.api.tail;

import net.dshbwlto.createbionics.Util.BionicsMathUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class VerticalSwingingTailHandler extends AbstractTailHandler {

    float speed;
    float amount;

    public float[] tailSwingXRots = new float[100];

    public VerticalSwingingTailHandler(Entity entity, int length, float lerpSpeed, float tailWaveSpeed, float tailWaveAmount) {
        super(entity, length, tailWaveSpeed, tailWaveAmount, lerpSpeed);
        this.speed = tailWaveSpeed;
        this.amount = tailWaveAmount;
    }

    @Override
    public float cumulativeXRot(int index) {
        float x = 0;
        for (int i = 1; i < index; i++) {
            x += tailSwingXRots[i];
        }
        return super.cumulativeXRot(index) + x;
    }

    /// Used for whale-like body types where the tail moves up and down.
    @Override
    public float getTailSwing(int i) {
        return Mth.sin((BionicsMathUtil.getTicksAndPartialTicks() * speed / 10) - i) * amount;
    }

    @Override
    public float tailXRot(int index) {
        tailSwingXRots[index] = (-xRot + tailXRots[index]) + getTailSwing(index);
        return super.tailXRot(index) + getTailSwing(index);
    }
}
