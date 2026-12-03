package net.dshbwlto.createbionics.ponder.custom;

import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import net.createmod.catnip.math.Pointing;
import net.createmod.ponder.api.element.ElementLink;
import net.createmod.ponder.api.element.EntityElement;
import net.createmod.ponder.api.element.WorldSectionElement;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.dshbwlto.createbionics.entity.BionicsEntities;
import net.dshbwlto.createbionics.entity.client.RobotVariant;
import net.dshbwlto.createbionics.entity.custom.MatchboxEntity;

import net.dshbwlto.createbionics.item.BionicsItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class MatchboxScenes {
    public static ElementLink<EntityElement> makeMatchbox(SceneBuilder scene, Vec3 pos) {
        return scene.world().createEntity(w -> {
            MatchboxEntity entity = new MatchboxEntity(BionicsEntities.MATCHBOX.get(), w);
            entity.setPos(pos.x, pos.y, pos.z);
            entity.xo = pos.x;
            entity.yo = pos.y;
            entity.zo = pos.z;
            WalkAnimationState animation = entity.walkAnimation;
            animation.update(-animation.position(), 1);
            animation.setSpeed(1);
            entity.yRotO = 90;
            entity.yBodyRot = 90;
            entity.yBodyRotO = 90;
            entity.setYRot(90);
            entity.yHeadRotO = 90;
            entity.yHeadRot = 90;
            entity.isInPonderScene = true;
            entity.setVariant(RobotVariant.ANDESITE);
            return entity;
        });
    }

    public static void matchboxUse(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("matchbox_use", "Using a Matchbox");
        scene.configureBasePlate(0, 0, 9);
        scene.scaleSceneView(0.9f);
        scene.showBasePlate();

        BlockPos matchboxPos = util.grid().at(4, 1, 4);

        ElementLink<EntityElement> matchbox = makeMatchbox(scene, Vec3.atBottomCenterOf(matchboxPos));
        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).invisible = true;
        });

        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(BionicsItems.MATCHBOX.asStack());

        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).setVariant(RobotVariant.ANDESITE);
            ((MatchboxEntity) entity).invisible = false;
            ((MatchboxEntity) entity).ponderDeployStart();
        });

        scene.idle(40);


        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Matchboxes require no additional parts after placing...");

        scene.idle(60);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Items.COAL));

        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).setFuel(10000);
            ((MatchboxEntity) entity).spawnFireParticles(false, 2);
        });

        scene.idle(40);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("... But still need fuel.");

        scene.idle(60);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Blocks.TORCH));

        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).setTorchCount(256);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("The back compartment can hold up to 4 stacks of torches.");

        scene.idle(80);

        Selection torch1 = util.select().position(4, 2, 2);
        scene.world().modifyBlocks(torch1, s -> Blocks.TORCH.defaultBlockState(), false);

        scene.world().showSection(util.select().layer(2), Direction.DOWN);

        scene.idle(20);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Your Matchbox will place them in dark places for you.");

        scene.idle(80);

        scene.world().hideSection(util.select().layer(2), Direction.UP);

        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 40)
                .rightClick()
                .whileSneaking();

        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).togglePlaceable(null);
            ((MatchboxEntity) entity).togglePlaceable(null);
        });

        scene.idle(60);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Placement mode can be toggled by shift-clicking.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.BRASS_INGOT.asStack());
        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).setVariant(RobotVariant.BRASS);
        });

        scene.idle(40);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Items.COPPER_INGOT.asItem()));
        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).setVariant(RobotVariant.COPPER);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("All robots have andesite alloy, brass, and copper variants.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).setVariant(RobotVariant.ANDESITE);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a Wrench to remove metal skins.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.ANDESITE_ALLOY.asStack());

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use Andesite Alloy to repair your Matchbox.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(matchboxPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .whileSneaking()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(matchbox, entity -> {
            ((MatchboxEntity) entity).ponderCollapseStart();
            ((MatchboxEntity) entity).setFuel(0);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(matchboxPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Fuel level, torches, and variant are retained after deconstruction.");

        scene.idle(80);

        scene.markAsFinished();
    }
}
