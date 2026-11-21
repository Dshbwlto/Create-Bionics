
package net.dshbwlto.createbionics.entity.custom;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.Create;
import com.simibubi.create.content.equipment.goggles.GoggleOverlayRenderer;
import net.dshbwlto.createbionics.CreateBionics;
import net.dshbwlto.createbionics.entity.api.MultiPartRobot;
import net.dshbwlto.createbionics.entity.api.music.MusicHandler;
import net.dshbwlto.createbionics.entity.client.RobotVariant;
import net.dshbwlto.createbionics.entity.part.GroundLevelSamplerPartEntity;
import net.dshbwlto.createbionics.entity.part.RobotPartEntity;
import net.dshbwlto.createbionics.entity.client.organ.layers.OrganGlow;
import net.dshbwlto.createbionics.item.BionicsItems;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class OrganEntity extends MultiPartRobot<RobotPartEntity> {
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    private boolean isInIdlePose() {
        return idlePoseTimeout > 0;
    }
    private int idlePoseTimeout = 0;
    public float x0 = (float) this.lerpYHeadRot;
    public float y0;
    public float serverYOffs;
    public float z0;
    public float headTurnXOffset = 0;
    public boolean inbetween;
    public PartPose headRot = PartPose.ZERO;
    public int headTurnIndex = 0;

    public RobotPartEntity chest;
    public RobotPartEntity neck;
    public RobotPartEntity head;
    public RobotPartEntity tail1a;
    public RobotPartEntity tail1b;
    public RobotPartEntity tail2a;
    public RobotPartEntity tail2b;
    public RobotPartEntity tail2c;

    public GroundLevelSamplerPartEntity leg_l1;
    public GroundLevelSamplerPartEntity leg_r1;
    public GroundLevelSamplerPartEntity leg_l2;
    public GroundLevelSamplerPartEntity leg_r2;

    public final AnimationState sitDownAnimationState = new AnimationState();
    public final AnimationState sitPoseAnimationState = new AnimationState();
    public final AnimationState sitUpAnimationState = new AnimationState();

    public final AnimationState lookAnimationState = new AnimationState();
    public final AnimationState shakeAnimationState = new AnimationState();
    public final AnimationState yawnAnimationState = new AnimationState();

    public MusicHandler musicHandler = new MusicHandler();

    public static final EntityDataAccessor<Integer> GLOW_COLOR =
            SynchedEntityData.defineId(OrganEntity.class, EntityDataSerializers.INT);

    public OrganEntity(EntityType<MultiPartRobot<?>> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected RobotPartEntity[] createParts() {
        this.chest = new RobotPartEntity(this, this, 3f, 3f, 0f, 3f, 3.5f, BionicsItems.ORGAN_CHEST.get(), false);
        this.neck = new RobotPartEntity(this, chest, 2.5f, 2.5f, 0f, 3.3f, 6.7f, BionicsItems.ORGAN_NECK.get(), false);
        this.head = new RobotPartEntity(this, neck, 2.5f, 2f, 0f, 3f, 9.8f, BionicsItems.ORGAN_HEAD.get(), false);

        this.tail1a = new RobotPartEntity(this, this, 2.5f, 2.5f, 0f, 3.8f, -3.2f, BionicsItems.ORGAN_TAIL_BASE.get(), false);
        this.tail1b = new RobotPartEntity(this, tail1a, 2.5f, 2.5f, 0f, 3.6f, -5.7f, BionicsItems.ORGAN_TAIL_BASE.get(), false);
        this.tail2a = new RobotPartEntity(this, tail1b, 2f, 2f, 0f, 3.9f, -7.9f, BionicsItems.ORGAN_TAIL_END.get(), false);
        this.tail2b = new RobotPartEntity(this, tail2a, 2f, 2f, 0f, 4f, -9.9f, BionicsItems.ORGAN_TAIL_END.get(), false);
        this.tail2c = new RobotPartEntity(this, tail2b, 2f, 2f, 0f, 4.1f, -11.9f, BionicsItems.ORGAN_TAIL_END.get(), false);

        this.leg_l1 = new GroundLevelSamplerPartEntity(this, this, 1, 1, 2, 0, 0, getPickResult().getItem());
        this.leg_r1 = new GroundLevelSamplerPartEntity(this, this, 1, 1, -2, 0, 0, getPickResult().getItem());
        this.leg_l2 = new GroundLevelSamplerPartEntity(this, this, 1, 1, 2, 1, 0, getPickResult().getItem());
        this.leg_r2 = new GroundLevelSamplerPartEntity(this, this, 1, 1, -2, 1, 0, getPickResult().getItem());

        return new RobotPartEntity[] {this.chest, this.neck, this.head, this.tail1a, this.tail1b, this.tail2a, this.tail2b, this.tail2c, this.leg_l1, this.leg_r1, this.leg_l2, this.leg_r2};
    }

    public int blinkCountdown = 0;

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    @Override
    public void registerGoals() {
        this.lookControl = new SmoothSwimmingLookControl(this, 1);

        this.goalSelector.addGoal(0, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(3, new FollowOwnerGoal(this, 1d, 15, 10) {
            @Override
            public boolean canUse() {
                return super.canUse() && getCommand() == 0 && getAssembly() >= 11 && isTame();
            }
        });
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0D, 70) {
            @Override
            public boolean canUse() {
                return super.canUse() && getAssembly() >= 11 && !isSitting();
            }
        });
        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
    }

    @Override
    public boolean shouldTryTeleportToOwner() {
        return distanceTo(Objects.requireNonNull(getOwner())) > 40;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 100d)
                .add(Attributes.MOVEMENT_SPEED, 0.25d)
                .add(Attributes.FOLLOW_RANGE, 30)
                .add(Attributes.KNOCKBACK_RESISTANCE, 100d)
                .add(Attributes.ATTACK_DAMAGE, 30)
                .add(Attributes.ENTITY_INTERACTION_RANGE, 40);
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return false;
    }

    @Override
    @Nullable
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Override
    public @Nullable ItemStack getPickResult() {
        return BionicsItems.ORGAN_MIDDLE.asStack();
    }


    /* ANIMATIONS */

    public void setUpAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 78;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
        if (this.isVisuallySitting()) {
            this.sitUpAnimationState.stop();
            if (this.isVisuallySittingDown()) {
                this.sitDownAnimationState.startIfStopped(this.tickCount);
                this.sitPoseAnimationState.stop();
            } else {
                this.sitDownAnimationState.stop();
                this.sitPoseAnimationState.startIfStopped(this.tickCount);
            }
        } else {
            this.sitDownAnimationState.stop();
            this.sitPoseAnimationState.stop();
            this.sitUpAnimationState.animateWhen(this.isInPoseTransition() && this.getPoseTime() >= 0L, this.tickCount);
        }
        if (random.nextFloat() < 0.005 && getCommand() == 2 && !isInIdlePose() && getAssembly() >= 11) {
            if (tickCount % 3 == 0) {
                this.shakeAnimationState.start(this.tickCount);
                idlePoseTimeout = 220;
            } else if (tickCount % 3 == 1) {
                this.lookAnimationState.start(this.tickCount);
                idlePoseTimeout = 220;
            } else {
                this.yawnAnimationState.start(this.tickCount);
                idlePoseTimeout = 220;
                blinkCountdown = 90;
                inbetween = true;
            }
        }
    }

    @Override
    public void tick() {
        super.tick();
        Player player = level().getNearestPlayer(this, 100);

        if (player != null && !CreateBionics.isDevUsername(player.getName().getString())) {
            remove(RemovalReason.DISCARDED);
        }

        if (debugString() != null && player != null) {
            player.displayClientMessage(Component.literal(debugString()), true);
        }

        if (this.isSitting()) {
            if (this.serverYOffs < 2.6f) {
                this.serverYOffs += 0.1f;
            }
        } else {
            if (this.serverYOffs > 0) {
                this.serverYOffs -= 0.1f;
            }
        }

        setFuel(1);
        this.yBodyRot = Mth.approachDegrees(this.yBodyRotO, this.getYRot(), 2);
        if (getAssembly() < 7) {
            tail1a.setDimensions(0, 0);
            tail1b.setDimensions(0, 0);
        }
        if (getAssembly() < 8) {
            tail2a.setDimensions(0, 0);
            tail2b.setDimensions(0, 0);
            tail2c.setDimensions(0, 0);
        }
        if (getAssembly() < 9) {
            chest.setDimensions(0, 0);
        }
        if (getAssembly() < 10) {
            neck.setDimensions(0, 0);
        }
        if (getAssembly() < 11) {
            head.setDimensions(0, 0);
        }

        idlePoseTimeout = idlePoseTimeout - 1;

        if (this.level().isClientSide()) {
            this.setUpAnimationStates();
        }

        playSoundScape(5, 5);

        this.chest.offsetFromParent(0f + headTurnXOffset(0.5f), 3f - this.serverYOffs, 3.5f - headTurnZOffset(0.3f));
        this.neck.offsetFromParent(0f + headTurnXOffset(2f), 3.3f - (this.serverYOffs * 0.8), 6.7f - headTurnZOffset(0.8f));
        this.head.offsetFromParent(0f + headTurnXOffset(4), 3f - (this.serverYOffs * 0.5), 9.8f - headTurnZOffset(1));

        this.tail1a.offsetFromParent(0f, 3.8f - this.serverYOffs, -3.2f);
        this.tail1b.offsetFromParent(0f + headTurnXOffset(1f), 3.6f - this.serverYOffs, -5.7f);
        this.tail2a.offsetFromParent(0f + headTurnXOffset(2), 3.9f - this.serverYOffs, -7.9f);
        this.tail2b.offsetFromParent(0f + headTurnXOffset(3f), 4f - this.serverYOffs, -9.9f);
        this.tail2c.offsetFromParent(0f + headTurnXOffset(4), 4.1f - this.serverYOffs, -11.9f);

        /* BLINKING */

        if (blinkCountdown > 0) {
            blinkCountdown = blinkCountdown - 1;
            inbetween = false;
        }
        if (Math.random() < 0.01f) {
            blinkCountdown = blinkCountdown + 6;
            inbetween = true;
        }

        /* STEAM EFFECTS */

        if (exhaustProgress > 0) {
            if (exhaustProgress < 21) {
                exhaustProgress = exhaustProgress + 1;
            } else {
                exhaustProgress = 0;
            }
        } else {
            if (random.nextFloat() < 0.001) {
                exhaustProgress = 1;
            }
        }

        /* sound */

        //CatnipServices.PLATFORM.executeOnClientOnly(() -> () -> this.tickAudio(1, isSitting()));
    }

    public String debugString() {
        Player player = level().getNearestPlayer(this, 100);
        return null;
    }

    float headTurnXOffset(float distance) {
        this.headTurnXOffset = Mth.clamp(yBodyRotO - yHeadRotO, -distance, distance);
        return Mth.clamp(yBodyRotO - yHeadRotO, -distance, distance);
    }
    float headTurnZOffset(float distance) {
        return Mth.abs(Mth.clamp(yBodyRotO - yHeadRotO, -distance, distance));
    }

    //test

    @Override
    public void aiStep() {
        super.aiStep();
    }

    /* SAVE DATA */

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        ///   Not yet, hotshot
        builder.define(GLOW_COLOR, 0);
        builder.define(VARIANT, 1);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Glow_Color", this.entityData.get(GLOW_COLOR));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        entityData.set(GLOW_COLOR, compound.getInt("Glow_Color"));
    }

    /* INTERACT */

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        /* TAME */
        if (!isTame()) {
            if (getAssembly() > 10) {
                if (this.level().isClientSide()) {
                    return InteractionResult.CONSUME;
                } else {
                    if (!EventHooks.onAnimalTame(this, player)) {
                        super.tame(player);
                        this.navigation.recomputePath();
                        this.setTarget(null);
                        this.level().broadcastEntityEvent(this, (byte) 7);
                    }
                    return InteractionResult.SUCCESS;
                }
            }
            super.mobInteract(player, hand);
        }
        if ((itemStack.is(Items.COPPER_INGOT)
                || itemStack.is(AllItems.ANDESITE_ALLOY)
                || itemStack.is(AllItems.BRASS_INGOT)
                || itemStack.is(AllItems.STURDY_SHEET))
                && isOwnedBy(player)) {
            dropIngot();
            setTypeVariant(itemStack);
            if (level().isClientSide) {
                return InteractionResult.SUCCESS;
            } else {
                itemStack.shrink(1);
            }
        } else if (itemStack.is(Items.REDSTONE) || itemStack.is(Items.REDSTONE_BLOCK) || itemStack.is(Items.BRUSH)) {
            dropRedstone(getGlow());
            setTypeGlow(itemStack);
            if (level().isClientSide) {
                return InteractionResult.SUCCESS;
            } else if (!itemStack.is(Items.BRUSH)) {
                itemStack.shrink(1);
            }

        } else if ((itemStack.is(BionicsItems.ROBOT_BUILDER) || (itemStack.is(getPart()))) && getAssembly() < 95) {
            setAssembly(getAssembly() + 1);
            if (!itemStack.is(BionicsItems.ROBOT_BUILDER.get())) {
                itemStack.shrink(1);
            }
            if (getAssembly() <= 10) {
                playSound(SoundEvents.NETHERITE_BLOCK_PLACE);
                player.displayClientMessage(Component.translatable("entity.createbionics.all.assembly", getPart().getDescription().getString()), true);
            } else {
                playSound(SoundEvents.NETHERITE_BLOCK_PLACE, 1, (float) getAssembly() / 50);
                if (getAssembly() < 95) {
                    player.displayClientMessage(Component.translatable("entity.createbionics.all.assembly", getPart().getDescription().getString())
                            .append(Component.literal(" x" + (95 - getAssembly()))), true);
                } else {
                    player.displayClientMessage(Component.literal(" "), true);
                }
            }
            if (getAssembly() == 7) {
                this.tail1a.setDimensions(2.5f, 2.5f);
                this.tail1b.setDimensions(2.5f, 2.5f);
            }
            if (getAssembly() == 8) {
                this.tail2a.setDimensions(2, 2);
                this.tail2b.setDimensions(2, 2);
                this.tail2c.setDimensions(2, 2);
            }
            if (getAssembly() == 9) {
                this.chest.setDimensions(3, 3);
            }
            if (getAssembly() == 10) {
                this.neck.setDimensions(2.5f, 2.5f);
            }
            if (getAssembly() == 11) {
                this.head.setDimensions(2.5f, 2.5f);
            }
            return InteractionResult.SUCCESS;
        } else if (itemStack.is(AllBlocks.RAILWAY_CASING.asItem())) {
            itemStack.shrink(1);
            heal(50);
            playSound(SoundEvents.SMITHING_TABLE_USE);
            return InteractionResult.CONSUME;
        } else if (itemStack.is(AllItems.WRENCH) && (isOwnedBy(player) || getAssembly() < 11)) {
            if (player.isShiftKeyDown()) {
                if (getAssembly() > 0) {
                    setAssembly(getAssembly() - 1);
                    spawnAtLocation(new ItemStack(getPart()));
                    if (getAssembly() <= 11) {
                        playSound(SoundEvents.NETHERITE_BLOCK_PLACE);
                    } else {
                        playSound(SoundEvents.NETHERITE_BLOCK_PLACE, 1, (float) getAssembly() / 50);
                    }
                    if (getAssembly() == 6) {
                        tail1a.setDimensions(0, 0);
                        tail1b.setDimensions(0, 0);
                    }
                    if (getAssembly() == 7) {
                        tail2a.setDimensions(0, 0);
                        tail2b.setDimensions(0, 0);
                        tail2c.setDimensions(0, 0);
                    }
                    if (getAssembly() == 8) {
                        chest.setDimensions(0, 0);
                    }
                    if (getAssembly() == 9) {
                        neck.setDimensions(0, 0);
                    }
                    if (getAssembly() == 10) {
                        head.setDimensions(0, 0);
                    }
                } else {
                    spawnAtLocation(new ItemStack(BionicsItems.ORGAN_MIDDLE.get()));
                    remove(RemovalReason.DISCARDED);
                }
            }
            return InteractionResult.SUCCESS;

        } else {
            if (isOwnedBy(player)) {
                if (!isInPoseTransition()) {
                    updateCommand(player);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        Player player = (Player) source.getEntity();
        if (player != null) {
            if (player.getItemInHand(InteractionHand.MAIN_HAND).is(AllItems.WRENCH)) {
                if (headTurnIndex == 0) {
                    headTurnIndex = 1;
                } else if (headTurnIndex == 1) {
                    headTurnIndex = 2;
                } else if (headTurnIndex == 2) {
                    headTurnIndex = 0;
                }
                return false;
            }
        }
        return super.hurt(source, amount);
    }

    /* VARIANTS */

    private void setGlowColor(int typeColor) {
        this.entityData.set(GLOW_COLOR, typeColor);
    }
    private void setTypeVariant(ItemStack itemStack) {
        if (itemStack.is(AllItems.ANDESITE_ALLOY)
                && getVariant() != RobotVariant.ANDESITE) {
            setVariant(RobotVariant.ANDESITE);
        } else if (itemStack.is(AllItems.BRASS_INGOT)
                && getVariant() != RobotVariant.BRASS) {
            setVariant(RobotVariant.BRASS);
        } else if (itemStack.getItem() == Items.COPPER_INGOT
                && getVariant() != RobotVariant.COPPER) {
            setVariant(RobotVariant.COPPER);
        } else if (itemStack.is(AllItems.STURDY_SHEET)
                && getVariant() != RobotVariant.STURDY_SHEET) {
            setVariant(RobotVariant.STURDY_SHEET);
        }
    }
    private void setTypeGlow(ItemStack itemStack) {
        if (itemStack.getItem() == Items.BRUSH && getGlow() != OrganGlow.DEFAULT) {
            setGlow(OrganGlow.DEFAULT);
        } else if (itemStack.is(Items.REDSTONE) && getGlow() != OrganGlow.REDSTONE1) {
            setGlow(OrganGlow.REDSTONE1);
        } else if (itemStack.is(Items.REDSTONE_BLOCK) && getGlow() != OrganGlow.REDSTONE2) {
            setGlow(OrganGlow.REDSTONE2);
        }
    }
    private void dropIngot() {
        if (getVariant() == RobotVariant.BRASS) {
            spawnAtLocation(new ItemStack(AllItems.BRASS_INGOT.asItem()));
        } else if (getVariant() == RobotVariant.COPPER) {
            spawnAtLocation(new ItemStack(Items.COPPER_INGOT));
        } else if (getVariant() == RobotVariant.ANDESITE) {
            spawnAtLocation(new ItemStack(AllItems.ANDESITE_ALLOY.asItem()));
        } else if (getVariant() == RobotVariant.STURDY_SHEET) {
            spawnAtLocation(new ItemStack(AllItems.STURDY_SHEET.asItem()));
        }
    }
    private void dropRedstone(OrganGlow glow) {
        if (getGlow() == OrganGlow.REDSTONE1) {
            spawnAtLocation(new ItemStack(Items.REDSTONE));
        } else if (getGlow() == OrganGlow.REDSTONE2) {
            spawnAtLocation(new ItemStack(Items.REDSTONE_BLOCK));
        }
    }
    public int getGlowColor() {
        return this.entityData.get(GLOW_COLOR);
    }
    public int getTypeVariant() {
        return entityData.get(VARIANT);
    }
    public OrganGlow getGlow() {
        return OrganGlow.byId(this.getGlowColor() & 255);
    }
    public RobotVariant getVariant() {
        return RobotVariant.byId(this.getTypeVariant() & 255);
    }
    public void setGlow(OrganGlow glow) {
        this.entityData.set(GLOW_COLOR, glow.getId() & 255);
    }
    public void setVariant(RobotVariant variant) {
        this.entityData.set(VARIANT, variant.getId() & 255);
    }

    /* STEAM */

    public int exhaustProgress = 0;

    /* ASSEMBLY */

    private Item getPart () {
        if (getAssembly() == 0 || getAssembly() == 1) {
            return (AllBlocks.RAILWAY_CASING.asItem());
        } else if (getAssembly() == 2 || getAssembly() == 3) {
            return (AllBlocks.METAL_GIRDER.asItem());
        } else if (getAssembly() == 4 || getAssembly() == 5) {
            return BionicsItems.ORGAN_FOOT.get();
        } else if (getAssembly() == 6) {
            return BionicsItems.ORGAN_TAIL_BASE.get();
        } else if (getAssembly() == 7) {
            return BionicsItems.ORGAN_TAIL_END.get();
        } else if (getAssembly() == 8) {
            return BionicsItems.ORGAN_CHEST.get();
        } else if (getAssembly() == 9) {
            return BionicsItems.ORGAN_NECK.get();
        } else if (getAssembly() == 10) {
            return BionicsItems.ORGAN_HEAD.get();
        } else {
            return AllBlocks.STEAM_WHISTLE.asItem();
        }
    }

    public static void buildTooltipComponent(OrganEntity entity, List<Component> tooltip) {
        tooltip.add(Component.literal("    Yeah you really shouldn't"));
        tooltip.add(Component.literal("    be looking at this."));
        tooltip.add(Component.literal(""));
        tooltip.add(Component.literal("    Back away slowly"));
    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        buildTooltipComponent(this, tooltip);
        return true;
    }

    //MUSIC//

    /*

    Instruments:
        Organ
        Kick*
        Snare*
        Hi hat*
        Ride*
        Tamb
        Shaker

    Song settings:
        Song name
        Author
        Should play randomly
        Date threshold for random playing
        Time signature
        BPM
        Target (Copper Organ, Redstone Organ, etc.)

    Note settings:
        Time code
        Pitch
        Duration
        Volume
        Vibrato
        Sustain

    Viewport Settings:
        Zoom
        Octave
        Highlight notes in key
        Cursor location
        Play/pause

     Music Editor:
        Show 2 full octaves
        Show highlighted notes in key
        Highlight note when hovering
        Play note when pressed
        Dynamic beat subdivision display

     */
}
