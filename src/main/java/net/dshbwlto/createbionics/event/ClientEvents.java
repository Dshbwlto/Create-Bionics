package net.dshbwlto.createbionics.event;

import com.mojang.blaze3d.systems.RenderSystem;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.dshbwlto.createbionics.CreateBionics;
import net.dshbwlto.createbionics.Util.RobotGoggleOverlayRenderer;
import net.dshbwlto.createbionics.item.custom.HeadsetItem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(modid = CreateBionics.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerRobotTooltip(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.HOTBAR, ResourceLocation.fromNamespaceAndPath(CreateBionics.MOD_ID, "entity_goggle_overlay"),
                (RobotGoggleOverlayRenderer::renderOverlay));
    }

    @SubscribeEvent
    public static void registerHeadsetOverlay(RegisterGuiLayersEvent event) {
        event.registerBelow(VanillaGuiLayers.HOTBAR, ResourceLocation.fromNamespaceAndPath(CreateBionics.MOD_ID, "entity_headset_overlay"),
                ((guiGraphics, deltaTracker) -> {
            int x = guiGraphics.guiWidth() / 2;
            int y = guiGraphics.guiHeight() / 2;

        }));
    }
}