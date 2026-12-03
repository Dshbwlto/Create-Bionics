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
import net.dshbwlto.createbionics.item.BionicsItems;
import net.minecraft.client.Minecraft;
import net.minecraft.core.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.block.entity.BannerPatterns;
import net.minecraft.world.phys.Vec3;

import java.util.concurrent.atomic.AtomicReference;

public class OxhaulerScenes {

    public static ElementLink<EntityElement> makeOxhauler(SceneBuilder scene, DyeColor color, Vec3 pos) {
        return scene.world().createEntity(w -> {
            OxhaulerEntity entity = new OxhaulerEntity(BionicsEntities.OXHAULER.get(), w);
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
            entity.setVariant(RobotVariant.BRASS);
            entity.showStand = true;
            entity.showStand = false;
            return entity;
        });
    }

    public static void oxhaulerBuildSequence(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("oxhauler_constructing", "Constructing an Oxhauler");
        scene.configureBasePlate(0, 0, 7);
        scene.scaleSceneView(1.0f);
        scene.showBasePlate();

        BlockPos oxhaulerPos = util.grid().at(3, 1, 3);
        BlockPos middle = util.grid().at(3, 3, 3);
        BlockPos rear = util.grid().at(4, 2, 3);
        BlockPos front = util.grid().at(2, 2, 3);
        BlockPos head = util.grid().at(1, 2, 3);

        scene.idle(20);

        scene.overlay().showControls(util.vector().blockSurface(middle, Direction.UP), Pointing.DOWN, 20)
                .rightClick()
                .withItem(BionicsItems.OXHAULER_MIDDLE.asStack());

        scene.idle(2);

        ElementLink<EntityElement> oxhauler = makeOxhauler(scene, DyeColor.RED, Vec3.atBottomCenterOf(oxhaulerPos));
        scene.world().modifyEntity(oxhauler, entity ->
            ((OxhaulerEntity) entity).showStand = true);

        scene.idle(50);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Robots are constructed with their corresponding item.");

        scene.idle(60);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).showRear = true;
        });
        scene.overlay().showControls(util.vector().blockSurface(rear, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(BionicsItems.OXHAULER_REAR.asStack());

        scene.idle(40);

        scene.world().modifyEntity(oxhauler, entity ->
            ((OxhaulerEntity) entity).showFront = true);
        scene.overlay().showControls(util.vector().blockSurface(front, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(BionicsItems.OXHAULER_FRONT.asStack());

        scene.idle(40);

        scene.world().modifyEntity(oxhauler, entity ->
            ((OxhaulerEntity) entity).showHead = true);
        scene.overlay().showControls(util.vector().blockSurface(head, Direction.UP), Pointing.DOWN, 30)
                .rightClick()
                .withItem(BionicsItems.OXHAULER_HEAD.asStack());

        scene.idle(40);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(middle))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Parts must be placed in the correct order.");

        scene.idle(80);

        scene.world().modifyEntity(oxhauler, entity -> {
                ((OxhaulerEntity) entity).setFuel(10000);
                ((OxhaulerEntity) entity).spawnFireParticles(false, 2);
                ((OxhaulerEntity) entity).showStand = false;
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
                .text("Robots are fueled with Coal, Charcoal...");

        scene.idle(50);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setFuel(20000);
            ((OxhaulerEntity) entity).spawnFireParticles(true, 2);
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

    public static void oxhaulerUse(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("oxhauler_use", "Using your Oxhauler");
        scene.configureBasePlate(0, 0, 7);
        scene.scaleSceneView(1);
        scene.showBasePlate();

        BlockPos oxhaulerPos = new BlockPos(3, 1, 3);

        Selection base = util.select().fromTo(7, 0, 27, 13, 0, 34);
        Selection dirt = util.select().fromTo(0, 0, 7, 7, 0, 13);
        Selection base2 = util.select().fromTo(0, 0, 14, 7, 0, 20);
        Selection dirt1 = util.select().fromTo(5, 0, 8, 5, 0, 12);
        Selection dirt2 = util.select().fromTo(4, 0, 8, 4, 0, 12);
        Selection dirt3 = util.select().fromTo(3, 0, 8, 3, 0, 12);
        Selection dirt4 = util.select().fromTo(2, 0, 8, 2, 0, 12);
        Selection dirt5 = util.select().fromTo(1, 0, 8, 1, 0, 12);
        Selection farmland = util.select().fromTo(0, 0, 21, 7, 1, 27);
        Selection wheat1 = util.select().fromTo(0, 2, 0, 0, 2, 0);

        ElementLink<WorldSectionElement> baseElement = scene.world().showIndependentSection(base, null);
        scene.world().moveSection(baseElement, new Vec3(-7, 0, -28), 0);

        ElementLink<EntityElement> oxhauler = makeOxhauler(scene, DyeColor.RED, Vec3.atBottomCenterOf(oxhaulerPos));
        scene.world().modifyEntity(oxhauler, entity -> {
                ((OxhaulerEntity) entity).showFront = true;
                ((OxhaulerEntity) entity).showRear = true;
                ((OxhaulerEntity) entity).showHead = true;
                ((OxhaulerEntity) entity).showStand = false;
                ((OxhaulerEntity) entity).showFlagpole = false;
                ((OxhaulerEntity) entity).setFuel(10000);
        });

        scene.idle(20);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(oxhaulerPos.above()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Oxhaulers have many uses beyond storage.");

        scene.idle(60);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .withItem(AllBlocks.MECHANICAL_PLOUGH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setPlough(true);
        });

        scene.idle(50);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(oxhaulerPos.above()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a mechanical plough to add a plough attachment.");

        scene.idle(60);

        ElementLink<WorldSectionElement> dirtElement = scene.world().showIndependentSection(dirt, Direction.DOWN);
        scene.world().moveSection(dirtElement, new Vec3(-7, 0, -7), 0);

        scene.idle(5);

        ElementLink<WorldSectionElement> base2Element = scene.world().showIndependentSection(base2, Direction.DOWN);
        scene.world().moveSection(base2Element, new Vec3(-14, 0, -14), 0);

        scene.idle(20);

        scene.world().moveSection(baseElement, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(dirtElement, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(base2Element, new Vec3(14, 0, 0), 120);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).animateVisualWalk = true;
        });

        scene.idle(70);

        scene.world().modifyBlocks(dirt1, s -> Blocks.FARMLAND.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(dirt2, s -> Blocks.FARMLAND.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(dirt3, s -> Blocks.FARMLAND.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(dirt4, s -> Blocks.FARMLAND.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(dirt5, s -> Blocks.FARMLAND.defaultBlockState(), false);

        scene.idle(20);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).animateVisualWalk = false;
        });

        scene.idle(20);

        scene.addKeyframe();

        scene.world().hideIndependentSection(baseElement, Direction.DOWN);
        scene.idle(5);
        scene.world().hideIndependentSection(dirtElement, Direction.DOWN);
        scene.idle(20);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .whileSneaking()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setPlough(false);
        });

        scene.idle(50);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .withItem(AllBlocks.MECHANICAL_HARVESTER.asStack());

        scene.idle(2);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setHarvester(true);
        });

        scene.idle(48);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(oxhaulerPos.above()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a Mechanical Harvester to add a harvester attachment.");

        scene.idle(60);

        ElementLink<WorldSectionElement> farmlandElement = scene.world().showIndependentSection(farmland, Direction.DOWN);
        Selection base3 = util.select().fromTo(0, 0, 28, 6, 0, 34);
        scene.world().moveSection(farmlandElement, new Vec3(-7, 0, -21), 0);
        scene.idle(5);
        ElementLink<WorldSectionElement> base3Element = scene.world().showIndependentSection(base3, Direction.DOWN);
        scene.world().moveSection(base3Element, new Vec3(-14, 0, -28), 0);

        Selection crops1 = util.select().fromTo(1, 0, 1, 1, 0, 5);
        Selection crops2 = util.select().fromTo(2, 0, 1, 2, 0, 5);
        Selection crops3 = util.select().fromTo(3, 0, 1, 3, 0, 2).add(util.select().fromTo(3, 0, 4, 3, 0, 5));
        Selection crops4 = util.select().fromTo(4, 0, 1, 4, 0, 5);
        Selection crops5 = util.select().fromTo(5, 0, 1, 5, 0, 5);

        ElementLink<WorldSectionElement> crops1Element = scene.world().showIndependentSection(crops1, Direction.UP);
        scene.world().modifyBlocks(crops1, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> crops2Element = scene.world().showIndependentSection(crops2, Direction.UP);
        scene.world().modifyBlocks(crops2, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> crops3Element = scene.world().showIndependentSection(crops3, Direction.UP);
        scene.world().modifyBlocks(crops3, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> crops4Element = scene.world().showIndependentSection(crops4, Direction.UP);
        scene.world().modifyBlocks(crops4, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> crops5Element = scene.world().showIndependentSection(crops5, Direction.UP);
        scene.world().modifyBlocks(crops5, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7), false);
        scene.idle(1);

        scene.world().moveSection(crops1Element, new Vec3(-7, 1, 0), 0);
        scene.world().moveSection(crops2Element, new Vec3(-7, 1, 0), 0);
        scene.world().moveSection(crops3Element, new Vec3(-7, 1, 0), 0);
        scene.world().moveSection(crops4Element, new Vec3(-7, 1, 0), 0);
        scene.world().moveSection(crops5Element, new Vec3(-7, 1, 0), 0);
        scene.world().showSection(util.select().layer(1), Direction.UP);

        scene.idle(20);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).animateVisualWalk = true;
        });

        scene.world().moveSection(base2Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(farmlandElement, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(base3Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(crops1Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(crops2Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(crops3Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(crops4Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(crops5Element, new Vec3(14, 0, 0), 120);

        scene.idle(8);
        scene.world().modifyBlocks(crops5, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 1), false);
        scene.idle(8);
        scene.world().modifyBlocks(crops4, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 1), false);
        scene.idle(8);
        scene.world().modifyBlocks(crops3, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 1), false);
        scene.idle(8);
        scene.world().modifyBlocks(crops2, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 1), false);
        scene.idle(8);
        scene.world().modifyBlocks(crops1, s -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 1), false);
        scene.idle(80);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).animateVisualWalk = false;
        });

        scene.idle(40);

        scene.addKeyframe();

        scene.world().hideIndependentSection(base2Element, Direction.DOWN);
        scene.idle(5);
        scene.world().hideIndependentSection(farmlandElement, Direction.DOWN);
        scene.world().hideIndependentSection(crops1Element, Direction.DOWN);
        scene.world().hideIndependentSection(crops2Element, Direction.DOWN);
        scene.world().hideIndependentSection(crops3Element, Direction.DOWN);
        scene.world().hideIndependentSection(crops4Element, Direction.DOWN);
        scene.world().hideIndependentSection(crops5Element, Direction.DOWN);

        scene.idle(20);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .whileSneaking()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setHarvester(false);
        });

        scene.idle(50);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .withItem(AllBlocks.MECHANICAL_DRILL.asStack());

        scene.idle(2);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setDrill(true);
        });

        scene.idle(48);

        scene.overlay().showText(40)
                .pointAt(util.vector().topOf(oxhaulerPos.above()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a Mechanical Drill to add a drill attachment.");

        scene.idle(60);

        Selection stoneBase = util.select().fromTo(0, 0, 35, 6, 5, 41);
        ElementLink<WorldSectionElement> stoneBaseElement = scene.world().showIndependentSection(stoneBase, Direction.DOWN);
        Selection base4 = util.select().fromTo(0, 0, 42, 6, 5, 48);
        scene.world().moveSection(stoneBaseElement, new Vec3(-7, 0, -35), 0);
        scene.idle(5);
        ElementLink<WorldSectionElement> base4Element = scene.world().showIndependentSection(base4, Direction.DOWN);
        scene.world().moveSection(base4Element, new Vec3(-14, 0, -42), 0);

        Selection stone1 = util.select().fromTo(8, 1, 16, 8, 3, 19);
        Selection stone2 = util.select().fromTo(9, 1, 16, 9, 3, 19);
        Selection stone3 = util.select().fromTo(10, 1, 16, 10, 3, 19);
        Selection stone4 = util.select().fromTo(11, 1, 16, 11, 3, 19);
        Selection stone5 = util.select().fromTo(12, 1, 16, 12, 3, 19);

        scene.world().showSection(util.select().layer(1), Direction.DOWN);
        scene.world().showSection(util.select().layer(2), Direction.DOWN);
        scene.world().showSection(util.select().layer(3), Direction.DOWN);

        ElementLink<WorldSectionElement> stone1Element = scene.world().showIndependentSection(stone1, Direction.DOWN);
        scene.world().modifyBlocks(stone1, s -> Blocks.STONE.defaultBlockState(), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> stone2Element = scene.world().showIndependentSection(stone2, Direction.DOWN);
        scene.world().modifyBlocks(stone2, s -> Blocks.STONE.defaultBlockState(), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> stone3Element = scene.world().showIndependentSection(stone3, Direction.DOWN);
        scene.world().modifyBlocks(stone3, s -> Blocks.STONE.defaultBlockState(), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> stone4Element = scene.world().showIndependentSection(stone4, Direction.DOWN);
        scene.world().modifyBlocks(stone4, s -> Blocks.STONE.defaultBlockState(), false);
        scene.idle(1);
        ElementLink<WorldSectionElement> stone5Element = scene.world().showIndependentSection(stone5, Direction.DOWN);
        scene.world().modifyBlocks(stone5, s -> Blocks.STONE.defaultBlockState(), false);
        scene.idle(1);

        scene.world().moveSection(stone1Element, new Vec3(-14, 0, -14), 0);
        scene.world().moveSection(stone2Element, new Vec3(-14, 0, -14), 0);
        scene.world().moveSection(stone3Element, new Vec3(-14, 0, -14), 0);
        scene.world().moveSection(stone4Element, new Vec3(-14, 0, -14), 0);
        scene.world().moveSection(stone5Element, new Vec3(-14, 0, -14), 0);

        scene.idle(20);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).animateVisualWalk = true;
        });

        scene.world().moveSection(base3Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(stoneBaseElement, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(base4Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(stone1Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(stone2Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(stone3Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(stone4Element, new Vec3(14, 0, 0), 120);
        scene.world().moveSection(stone5Element, new Vec3(14, 0, 0), 120);

        scene.idle(8);
        scene.world().modifyBlocks(stone5, s -> Blocks.AIR.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(stone4, s -> Blocks.AIR.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(stone3, s -> Blocks.AIR.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(stone2, s -> Blocks.AIR.defaultBlockState(), false);
        scene.idle(8);
        scene.world().modifyBlocks(stone1, s -> Blocks.AIR.defaultBlockState(), false);
        scene.idle(80);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).animateVisualWalk = false;
        });

        scene.idle(40);

        scene.addKeyframe();

        scene.world().hideIndependentSection(base3Element, Direction.DOWN);
        scene.idle(5);
        scene.world().hideIndependentSection(stoneBaseElement, Direction.DOWN);


        scene.idle(20);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .whileSneaking()
                .withItem(AllItems.WRENCH.asStack());

        scene.idle(2);

        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setDrill(false);
        });

        scene.idle(20);

        scene.markAsFinished();
    }

    public static void oxhaulerCustomization(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("oxhauler_customization", "Customizing your Oxhauler");
        scene.configureBasePlate(0, 0, 7);
        scene.scaleSceneView(1);
        scene.showBasePlate();

        BlockPos oxhaulerPos = new BlockPos(3, 1, 3);

        Selection base = util.select().fromTo(7, 0, 27, 13, 0, 34);

        ElementLink<WorldSectionElement> baseElement = scene.world().showIndependentSection(base, null);
        scene.world().moveSection(baseElement, new Vec3(-7, 0, -28), 0);

        ElementLink<EntityElement> oxhauler = makeOxhauler(scene, DyeColor.RED, Vec3.atBottomCenterOf(oxhaulerPos));
        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).showFront = true;
            ((OxhaulerEntity) entity).showRear = true;
            ((OxhaulerEntity) entity).showHead = true;
            ((OxhaulerEntity) entity).showStand = false;
            ((OxhaulerEntity) entity).showFlagpole = false;
            ((OxhaulerEntity) entity).setFuel(10000);
        });

        scene.idle(40);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .withItem(AllItems.ANDESITE_ALLOY.asStack());
        scene.idle(2);
        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setVariant(RobotVariant.ANDESITE);
        });

        scene.idle(60);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .withItem(new ItemStack(Items.COPPER_INGOT));
        scene.idle(2);
        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setVariant(RobotVariant.COPPER);
        });

        scene.idle(60);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(oxhaulerPos.above()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("All robots can be customized with andesite alloy, brass, or copper.");

        scene.idle(80);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .rightClick()
                .whileSneaking()
                .withItem(AllItems.WRENCH.asStack());
        scene.idle(2);
        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setVariant(RobotVariant.BRASS);
        });

        scene.idle(50);

        scene.overlay().showText(30)
                .pointAt(util.vector().topOf(oxhaulerPos.above()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a Wrench to remove metal skins.");

        scene.idle(50);

        scene.rotateCameraY(90);

        scene.idle(40);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above().east()), Pointing.DOWN, 30)
                .withItem(new ItemStack(Items.BLUE_BANNER));
        scene.idle(2);
        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setBanner(new ItemStack(Items.BLUE_BANNER));
            ((OxhaulerEntity) entity).showFlagpole = true;
        });

        scene.idle(50);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(oxhaulerPos.above().east()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Put a banner in the inventory banner slot for more customization.");

        scene.idle(80);


        RegistryAccess registryAccess = Minecraft.getInstance().level.registryAccess();
        ItemStack stack = new ItemStack(Items.BLUE_BANNER);

        stack.update(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY, (p_330070_) ->
                (new BannerPatternLayers.Builder()).addAll(p_330070_).add(registryAccess.holderOrThrow(BannerPatterns.CROSS), DyeColor.BLACK)
                        .add(registryAccess.holderOrThrow(BannerPatterns.RHOMBUS_MIDDLE), DyeColor.LIGHT_BLUE)
                        .add(registryAccess.holderOrThrow(BannerPatterns.CURLY_BORDER), DyeColor.LIGHT_BLUE)
                        .add(registryAccess.holderOrThrow(BannerPatterns.FLOWER), DyeColor.BLACK)
                        .add(registryAccess.holderOrThrow(BannerPatterns.BORDER), DyeColor.BLACK)
                        .build());

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above().east()), Pointing.DOWN, 30)
                .withItem(stack);

        scene.idle(2);
        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setBanner(stack);
        });

        scene.idle(50);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(oxhaulerPos.above().east()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Customized banners also work.");

        scene.idle(80);

        scene.rotateCameraY(-90);
        scene.world().modifyEntity(oxhauler, entity -> {
            ((OxhaulerEntity) entity).setBanner(ItemStack.EMPTY);
            ((OxhaulerEntity) entity).showFlagpole = false;
        });

        scene.idle(80);

        scene.overlay().showControls(util.vector().topOf(oxhaulerPos.above()), Pointing.DOWN, 30)
                .withItem(AllItems.BRASS_INGOT.asStack())
                .rightClick();

        scene.idle(50);

        scene.overlay().showText(60)
                .pointAt(util.vector().topOf(oxhaulerPos.above()))
                .attachKeyFrame()
                .placeNearTarget()
                .text("Use a Brass Ingot to repair your Oxhauler.");

        scene.idle(80);

        scene.markAsFinished();
    }
}
