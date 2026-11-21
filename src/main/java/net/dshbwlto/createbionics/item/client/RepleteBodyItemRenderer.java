
package net.dshbwlto.createbionics.item.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.dshbwlto.createbionics.CreateBionics;
import net.dshbwlto.createbionics.Util.BionicsPartialModels;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class RepleteBodyItemRenderer extends CustomRenderedItemModelRenderer {

    @Override
    protected void render(ItemStack stack, CustomRenderedItemModel model, PartialItemModelRenderer renderer, ItemDisplayContext transformType, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        renderer.render(BionicsPartialModels.REPLETE_BODY.get(), light);

        ms.translate(0, 0, 2);
        renderer.render(BionicsPartialModels.REPLETE_REAR.get(), light);
        ms.translate(0, 0, -2);

        ms.mulPose(Axis.ZN.rotation(Mth.PI / -18));
        renderer.render(BionicsPartialModels.REPLETE_CARAPACE_FRONT_L.get(), light);
        ms.translate(0, 0, 1);
        renderer.render(BionicsPartialModels.REPLETE_CARAPACE_REAR_L.get(), light);
        ms.translate(0, 0, -1);
        ms.mulPose(Axis.ZN.rotation(Mth.PI / 18));

        ms.mulPose(Axis.ZN.rotation(Mth.PI / 18));
        renderer.render(BionicsPartialModels.REPLETE_CARAPACE_FRONT_R.get(), light);
        ms.translate(0, 0, 1);
        renderer.render(BionicsPartialModels.REPLETE_CARAPACE_REAR_R.get(), light);
        ms.translate(0, 0, -1);
        ms.mulPose(Axis.ZN.rotation(Mth.PI / -18));

        ms.translate(0,0,1);
        ms.mulPose(Axis.XN.rotation(Mth.PI / -14.4f));
        renderer.render(BionicsPartialModels.REPLETE_JOINTS.get(), light);
    }
}
