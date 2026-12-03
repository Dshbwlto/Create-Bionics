package net.dshbwlto.createbionics.ponder.custom;

import com.simibubi.create.AllBlocks;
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
import net.dshbwlto.createbionics.entity.custom.OxhaulerEntity;
import net.dshbwlto.createbionics.entity.custom.RepleteEntity;
import net.dshbwlto.createbionics.entity.custom.SeekerEntity;
import net.dshbwlto.createbionics.item.BionicsItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

public class RepleteScenes {
    public static ElementLink<EntityElement> makeReplete(SceneBuilder scene, Vec3 pos) {
        return scene.world().createEntity(w -> {
            RepleteEntity entity = new RepleteEntity(BionicsEntities.REPLETE.get(), w);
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
            return entity;
        });
    }

    public static void repleteBuildSequence(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("replete_constructing", "Constructing a Replete");
        scene.configureBasePlate(0, 0, 7);
        scene.scaleSceneView(0.6f);
        scene.showBasePlate();

        BlockPos repletePos = util.grid().at(3, 1, 3);
        BlockPos middle = util.grid().at(2, 2, 3);
        BlockPos rear = util.grid().at(4, 2, 3);
        BlockPos front = util.grid().at(2, 2, 3);
        BlockPos head = util.grid().at(1, 2, 3);

        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(BionicsItems.REPLETE_BODY.asStack());

        scene.idle(2);

        ElementLink<EntityElement> replete = makeReplete(scene, Vec3.atBottomCenterOf(repletePos));
        scene.world().modifyEntity(replete, entity ->
                ((RepleteEntity) entity).setVariant(RobotVariant.COPPER));

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Robots are constructed with their corresponding item.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(middle.south().west(), Direction.UP), Pointing.DOWN, 10)
                .rightClick()
                .withItem(BionicsItems.REPLETE_LEG.asStack());
        scene.world().modifyEntity(replete, entity ->
            ((RepleteEntity) entity).showleg1L = true);
        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle.north().west(), Direction.UP), Pointing.DOWN, 10)
                .rightClick()
                .withItem(BionicsItems.REPLETE_LEG.asStack());
        scene.world().modifyEntity(replete, entity ->
            ((RepleteEntity) entity).showleg1R = true);
        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle.south(), Direction.UP), Pointing.DOWN, 10)
                .rightClick()
                .withItem(BionicsItems.REPLETE_LEG.asStack());
        scene.world().modifyEntity(replete, entity ->
            ((RepleteEntity) entity).showleg2L = true);
        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle.north(), Direction.UP), Pointing.DOWN, 10)
                .rightClick()
                .withItem(BionicsItems.REPLETE_LEG.asStack());
        scene.world().modifyEntity(replete, entity ->
            ((RepleteEntity) entity).showleg2R = true);
        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle.south().east(), Direction.UP), Pointing.DOWN, 10)
                .rightClick()
                .withItem(BionicsItems.REPLETE_LEG.asStack());
        scene.world().modifyEntity(replete, entity ->
            ((RepleteEntity) entity).showleg3L = true);
        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle.north().east(), Direction.UP), Pointing.DOWN, 10)
                .rightClick()
                .withItem(BionicsItems.REPLETE_LEG.asStack());
        scene.world().modifyEntity(replete, entity ->
            ((RepleteEntity) entity).showleg3R = true);
        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(rear.west(), Direction.UP), Pointing.DOWN, 10)
                .rightClick()
                .withItem(AllBlocks.MECHANICAL_PUMP.asStack());
        scene.world().modifyEntity(replete, entity ->
            ((RepleteEntity) entity).showPump = true);
        scene.idle(20);

        scene.addKeyframe();

        scene.overlay().showControls(util.vector().blockSurface(rear.above().west(), Direction.UP), Pointing.LEFT, 7)
                .rightClick()
                .withItem(AllBlocks.FLUID_TANK.asStack());
        scene.idle(2);
        scene.world().modifyEntity(replete, entity -> {
                    ((RepleteEntity) entity).showTank = true;
                    ((RepleteEntity) entity).showTankSingle = true;
                    ((RepleteEntity) entity).ponderTankOffset = -20;
                });
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(rear.above(2).east(), Direction.UP), Pointing.RIGHT, 7)
                .rightClick()
                .withItem(AllBlocks.FLUID_TANK.asStack());
        scene.world().modifyEntity(replete, entity -> {
                    ((RepleteEntity) entity).showTankSingle = false;
                    ((RepleteEntity) entity).showTankBottom = true;
                    ((RepleteEntity) entity).showTankTop = true;
                    ((RepleteEntity) entity).ponderTankOffset = -32;
        });
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(rear.above(3).west(), Direction.UP), Pointing.LEFT, 7)
                .rightClick()
                .withItem(AllBlocks.FLUID_TANK.asStack());
        scene.world().modifyEntity(replete, entity -> {
                    ((RepleteEntity) entity).showTank3 = true;
                    ((RepleteEntity) entity).ponderTankOffset = -48;
                });
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(rear.above(4).east(), Direction.UP), Pointing.RIGHT, 7)
                .rightClick()
                .withItem(AllBlocks.FLUID_TANK.asStack());
        scene.world().modifyEntity(replete, entity -> {
                    ((RepleteEntity) entity).showTank4 = true;
                    ((RepleteEntity) entity).ponderTankOffset = -64;
                });
        scene.idle(5);
        scene.overlay().showControls(util.vector().blockSurface(rear.above(5).west(), Direction.UP), Pointing.LEFT, 7)
                .rightClick()
                .withItem(AllBlocks.FLUID_TANK.asStack());
        scene.world().modifyEntity(replete, entity -> {
                    ((RepleteEntity) entity).showTank5 = true;
                    ((RepleteEntity) entity).ponderTankOffset = -80;
                });
        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Parts must be placed in the correct order.");

        scene.idle(80);

        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).setFuel(10000);
            ((RepleteEntity) entity).spawnFireParticles(false, 4);
        });

        scene.idle(2);

        scene.overlay().showControls(util.vector().blockSurface(middle, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(new ItemStack(Items.COAL));
        scene.idle(50);

        scene.overlay().showText(30)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Robots are fueled with Coal, Charcoal...,");

        scene.idle(50);

        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).setFuel(20000);
            ((RepleteEntity) entity).spawnFireParticles(true, 2);
        });

        scene.idle(2);

        scene.overlay().showControls(util.vector().blockSurface(middle, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(AllItems.BLAZE_CAKE.asStack());
        scene.idle(50);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("or Blaze Cakes.");

        scene.idle(80);

        scene.markAsFinished();
    }

    public static void repleteUse(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("replete_use", "Using your Replete");
        scene.configureBasePlate(0, 0, 7);
        scene.scaleSceneView(0.6f);
        scene.showBasePlate();

        BlockPos repletePos = util.grid().at(3, 1, 3);
        BlockPos middle = util.grid().at(2, 2, 3);
        BlockPos rear = util.grid().at(4, 2, 3);
        BlockPos front = util.grid().at(2, 2, 3);
        BlockPos head = util.grid().at(1, 2, 3);

        Selection base = util.select().fromTo(0, 0, 7, 7, 0, 13);
        ElementLink<WorldSectionElement> baseElement = scene.world().showIndependentSection(base, null);
        scene.world().moveSection(baseElement, new Vec3(0, 0, -7), 0);

        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(BionicsItems.REPLETE_BODY.asStack());

        scene.idle(2);

        ElementLink<EntityElement> replete = makeReplete(scene, Vec3.atBottomCenterOf(repletePos));
        scene.world().modifyEntity(replete, entity -> {
                ((RepleteEntity) entity).setVariant(RobotVariant.COPPER);
                ((RepleteEntity) entity).showTank = true;
                ((RepleteEntity) entity).showTankCap = true;
                ((RepleteEntity) entity).showTankTop = true;
                ((RepleteEntity) entity).showTankBottom = true;
                ((RepleteEntity) entity).showTank3 = true;
                ((RepleteEntity) entity).showTank4 = true;
                ((RepleteEntity) entity).showTank5 = true;
                ((RepleteEntity) entity).ponderTankOffset = -80;
                ((RepleteEntity) entity).showPump = true;
                ((RepleteEntity) entity).showleg1L = true;
                ((RepleteEntity) entity).showleg1R = true;
                ((RepleteEntity) entity).showleg2L = true;
                ((RepleteEntity) entity).showleg2R = true;
                ((RepleteEntity) entity).showleg3L = true;
                ((RepleteEntity) entity).showleg3R = true;
                });

        scene.idle(60);

        scene.overlay().showControls(util.vector().blockSurface(middle, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(new ItemStack(Items.LAVA_BUCKET));
        scene.idle(2);

        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(5000);
        });

        scene.idle(50);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a bucket to add fluid to your Replete.");

        scene.idle(80);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(160000);
        });

        scene.idle(20);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Up to 160 buckets worth can be stored at once.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(middle, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(new ItemStack(Items.BUCKET));
        scene.idle(2);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(140000);
        });
        scene.idle(50);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use an empty bucket to remove fluid.");

        scene.idle(80);

        Selection lava = util.select().fromTo(0, 0, 14, 7, 0, 20);
        ElementLink<WorldSectionElement> lavaElement = scene.world().showIndependentSection(lava, Direction.DOWN);
        scene.world().moveSection(lavaElement, new Vec3(-7, 0, -14), 0);
        Selection base2 = util.select().fromTo(0, 0, 21, 7, 0, 27);
        ElementLink<WorldSectionElement> base2Element = scene.world().showIndependentSection(base2, Direction.DOWN);
        scene.world().moveSection(base2Element, new Vec3(-14, 0, -21), 0);

        scene.idle(40);

        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).animateWalk = true;
            ((RepleteEntity) entity).idleAnimationTimeout = 0;
        });
        scene.world().moveSection(baseElement, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(lavaElement, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(base2Element, new Vec3(14, 0, 0), 120);

        scene.idle(20);
        Selection lava1 = util.select().fromTo(5, 0, 16, 5, 0, 16).add(util.select().fromTo(5, 0, 18, 5, 0, 19));
        Selection lava2 = util.select().fromTo(4, 0, 16, 4, 0, 18);
        Selection lava3 = util.select().fromTo(3, 0, 17, 3, 0, 18);
        Selection lava4 = util.select().fromTo(2, 0, 16, 2, 0, 19);
        Selection lava5 = util.select().fromTo(1, 0, 15, 1, 0, 17);

        scene.world().modifyBlocks(lava1, s -> Blocks.AIR.defaultBlockState(), false);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(143000);
        });
        scene.idle(8);
        scene.world().modifyBlocks(lava2, s -> Blocks.AIR.defaultBlockState(), false);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(146000);
        });
        scene.idle(8);
        scene.world().modifyBlocks(lava3, s -> Blocks.AIR.defaultBlockState(), false);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(148000);
        });
        scene.idle(8);
        scene.world().modifyBlocks(lava4, s -> Blocks.AIR.defaultBlockState(), false);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(152000);
        });
        scene.idle(8);
        scene.world().modifyBlocks(lava5, s -> Blocks.AIR.defaultBlockState(), false);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).ponderFluidStack.setAmount(155000);
        });

        scene.idle(68);
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).animateWalk = false;
        });
        scene.idle(20);

        scene.world().hideIndependentSection(baseElement, Direction.DOWN);
        scene.idle(5);
        scene.world().hideIndependentSection(lavaElement, Direction.DOWN);

        scene.idle(20);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Matching fluids are absorbed and added to the Replete's tank.");

        scene.idle(80);
        scene.markAsFinished();
    }

    public static void repleteCustomization(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("replete_customization", "Customizing your Replete");
        scene.configureBasePlate(0, 0, 7);
        scene.scaleSceneView(0.6f);
        scene.showBasePlate();

        BlockPos repletePos = util.grid().at(3, 1, 3);
        BlockPos middle = util.grid().at(2, 2, 3);
        BlockPos rear = util.grid().at(4, 2, 3);
        BlockPos front = util.grid().at(2, 2, 3);
        BlockPos head = util.grid().at(1, 2, 3);

        Selection base = util.select().fromTo(0, 0, 7, 7, 0, 13);
        ElementLink<WorldSectionElement> baseElement = scene.world().showIndependentSection(base, null);
        scene.world().moveSection(baseElement, new Vec3(0, 0, -7), 0);

        ElementLink<EntityElement> replete = makeReplete(scene, Vec3.atBottomCenterOf(repletePos));
        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).setVariant(RobotVariant.COPPER);
            ((RepleteEntity) entity).showTank = true;
            ((RepleteEntity) entity).showTankCap = true;
            ((RepleteEntity) entity).showTankTop = true;
            ((RepleteEntity) entity).showTankBottom = true;
            ((RepleteEntity) entity).showTank3 = true;
            ((RepleteEntity) entity).showTank4 = true;
            ((RepleteEntity) entity).showTank5 = true;
            ((RepleteEntity) entity).ponderTankOffset = -80;
            ((RepleteEntity) entity).showPump = true;
            ((RepleteEntity) entity).showleg1L = true;
            ((RepleteEntity) entity).showleg1R = true;
            ((RepleteEntity) entity).showleg2L = true;
            ((RepleteEntity) entity).showleg2R = true;
            ((RepleteEntity) entity).showleg3L = true;
            ((RepleteEntity) entity).showleg3R = true;
        });
        scene.idle(60);


        scene.overlay().showControls(util.vector().blockSurface(repletePos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.ANDESITE_ALLOY.asStack());
        scene.idle(2);

        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).setVariant(RobotVariant.ANDESITE);
        });

        scene.idle(40);

        scene.overlay().showControls(util.vector().blockSurface(repletePos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.BRASS_INGOT.asStack());
        scene.idle(2);

        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).setVariant(RobotVariant.BRASS);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(repletePos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("All robots have andesite alloy, brass, and copper variants.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(repletePos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(replete, entity -> {
            ((RepleteEntity) entity).setVariant(RobotVariant.COPPER);
        });

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(repletePos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a Wrench to remove metal skins.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().blockSurface(repletePos, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(new ItemStack(Items.COPPER_INGOT));

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().centerOf(repletePos))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use Copper Ingots to repair your Replete");

        scene.idle(80);

    }
}
