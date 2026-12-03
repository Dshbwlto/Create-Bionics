
package net.dshbwlto.createbionics.entity.custom;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import net.dshbwlto.createbionics.CreateBionics;
import net.dshbwlto.createbionics.entity.api.AbstractRobot;
import net.dshbwlto.createbionics.entity.api.music.MusicHandler;
import net.dshbwlto.createbionics.entity.api.part.BionicsPartEntity;
import net.dshbwlto.createbionics.entity.api.part.BionicsTailPartEntity;
import net.dshbwlto.createbionics.entity.api.tail.AbstractTailHandler;
import net.dshbwlto.createbionics.entity.api.tail.HorizontalSwingingTailHandler;
import net.dshbwlto.createbionics.entity.client.RobotVariant;
import net.dshbwlto.createbionics.entity.client.organ.layers.OrganGlow;
import net.dshbwlto.createbionics.item.BionicsItems;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.PartEntity;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class OrganEntity extends AbstractRobot {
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
    public AbstractTailHandler tailHandler;

    public final AnimationState sitDownAnimationState = new AnimationState();
    public final AnimationState sitPoseAnimationState = new AnimationState();
    public final AnimationState sitUpAnimationState = new AnimationState();

    public final AnimationState lookAnimationState = new AnimationState();
    public final AnimationState shakeAnimationState = new AnimationState();
    public final AnimationState yawnAnimationState = new AnimationState();

    public BionicsPartEntity target;

    public BionicsPartEntity[] allParts;

    public static final EntityDataAccessor<Integer> GLOW_COLOR =
            SynchedEntityData.defineId(OrganEntity.class, EntityDataSerializers.INT);

    public OrganEntity(EntityType entityType, Level level) {
        super(entityType, level);
        this.tailHandler = new HorizontalSwingingTailHandler(this, 2, 0.1f, 1, 1);
        this.target = new BionicsTailPartEntity(this, this, 1, 1);
        this.allParts = new BionicsPartEntity[] {target};
    }

    public int blinkCountdown = 0;

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    @Override
    public void registerGoals() {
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

    @Override
    public boolean isMultipartEntity() {
        return true;
    }

    @Override
    public @Nullable PartEntity<?>[] getParts() {
        return allParts;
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
        this.tailHandler.tailTick(getYRot(), getXRot());
        tickMultipart();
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

        idlePoseTimeout = idlePoseTimeout - 1;

        if (this.level().isClientSide()) {
            this.setUpAnimationStates();
        }

        playSoundScape(5, 5);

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

    public void tickMultipart() {
        Vec3[] avector3d = new Vec3[this.allParts.length];
        for (int j = 0; j < this.allParts.length; ++j) {
            avector3d[j] = new Vec3(this.allParts[j].getX(), this.allParts[j].getY(), this.allParts[j].getZ());
        }

        if (navigation.isInProgress()) {
            this.target.setPos(navigation.getTargetPos().getCenter() == null ? navigation.getTargetPos().getCenter() : position());
        } else {
            this.target.setPos(position());
        }

        for (int l = 0; l < this.allParts.length; ++l) {
            this.allParts[l].xo = avector3d[l].x;
            this.allParts[l].yo = avector3d[l].y;
            this.allParts[l].zo = avector3d[l].z;
            this.allParts[l].xOld = avector3d[l].x;
            this.allParts[l].yOld = avector3d[l].y;
            this.allParts[l].zOld = avector3d[l].z;
        }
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
