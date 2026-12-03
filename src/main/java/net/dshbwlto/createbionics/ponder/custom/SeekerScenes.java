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
import net.dshbwlto.createbionics.entity.client.seeker.SeekerPickaxe;
import net.dshbwlto.createbionics.entity.custom.MatchboxEntity;
import net.dshbwlto.createbionics.entity.custom.SeekerEntity;
import net.dshbwlto.createbionics.item.BionicsItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class SeekerScenes {
    public static ElementLink<EntityElement> makeSeeker(SceneBuilder scene, Vec3 pos) {
        return scene.world().createEntity(w -> {
            SeekerEntity entity = new SeekerEntity(BionicsEntities.SEEKER.get(), w);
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

    public static void seekerUse(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("seeker_use", "Using a Seeker");
        scene.configureBasePlate(0, 0, 9);
        scene.scaleSceneView(0.9f);
        scene.showBasePlate();

        BlockPos seekerPos = util.grid().at(4, 1, 4);

        ElementLink<EntityElement> seeker = makeSeeker(scene, Vec3.atBottomCenterOf(seekerPos));
        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).invisible = true;
        });

        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(BionicsItems.SEEKER.asStack());

        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).invisible = false;
            ((SeekerEntity) entity).ponderDeployStart();
        });

        scene.idle(40);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Seekers require no additional parts after placing...");

        scene.idle(60);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Items.COAL));

        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).setFuel(10000);
            ((SeekerEntity) entity).spawnFireParticles(false, 2);
        });

        scene.idle(40);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("... But still need fuel.");

        scene.idle(60);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Items.DIAMOND));

        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).beginSearch(new ItemStack(Items.DIAMOND));
        });

        scene.idle(40);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("When given an item, it will search the surrounding area for a corresponding ore.");

        scene.idle(60);

        Selection ore = util.select().position(1, 0, 7);
        ElementLink<WorldSectionElement> oreElement = scene.world().showIndependentSection(ore, Direction.UP);
        scene.world().modifyBlocks(ore, s -> Blocks.DIAMOND_ORE.defaultBlockState(), false);
        scene.idle(1);
        scene.world().moveSection(oreElement, new Vec3(0, 1, 0), 0);

        scene.idle(30);

        scene.overlay().showText(20)
                .pointAt(util.vector().topOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("When one is found...");

        scene.idle(40);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).scanning = false;
            ((SeekerEntity) entity).ponderDigStart();
        });

        scene.idle(30);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).ponderSprintParticles();
            ((SeekerEntity) entity).invisible = true;
        });

        scene.idle(30);

        scene.world().modifyBlocks(ore, s -> Blocks.GRAVEL.defaultBlockState(), true);

        scene.idle(20);

        scene.overlay().showText(30)
                .pointAt(util.vector().blockSurface(seekerPos.west(3).south(3), Direction.NORTH))
                .attachKeyFrame()
                .placeNearTarget()
                .text("... The Seeker will dig to it...");

        scene.idle(50);

        scene.world().hideIndependentSection(oreElement, Direction.DOWN);
        scene.idle(15);
        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).invisible = false;
            ((SeekerEntity) entity).ponderReturnStart();
        });
        scene.world().modifyBlocks(ore, s -> Blocks.SNOW_BLOCK.defaultBlockState(), false);

        scene.idle(20);

        scene.overlay().showText(30)
                .pointAt(util.vector().centerOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("... And bring it back.");

        scene.idle(50);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Items.DIAMOND_PICKAXE));

        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).setPickaxe(SeekerPickaxe.DIAMOND);
        });

        scene.idle(40);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Items.NETHERITE_PICKAXE));

        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).setPickaxe(SeekerPickaxe.NETHERITE);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Giving your Seeker a better pickaxe will let it dig faster.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .whileSneaking()
                .withItem(AllItems.BRASS_INGOT.asStack());
        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).setVariant(RobotVariant.BRASS);
        });

        scene.idle(40);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .whileSneaking()
                .withItem(new ItemStack(Items.COPPER_INGOT.asItem()));
        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).setVariant(RobotVariant.COPPER);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("All robots have andesite alloy, brass, and copper variants.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).setVariant(RobotVariant.ANDESITE);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a Wrench to remove metal skins.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.ANDESITE_ALLOY.asStack());

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use Andesite Alloy to repair your Seeker");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(seekerPos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .whileSneaking()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(seeker, entity -> {
            ((SeekerEntity) entity).ponderCollapseStart();
            ((SeekerEntity) entity).setFuel(0);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(seekerPos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Fuel level, pickaxe type, and variant are retained after deconstruction.");

        scene.idle(80);

        scene.markAsFinished();
    }
}
