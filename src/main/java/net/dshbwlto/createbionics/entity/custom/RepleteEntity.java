
package net.dshbwlto.createbionics.entity.custom;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllSoundEvents;
import com.simibubi.create.foundation.utility.CreateLang;
import net.createmod.catnip.lang.LangBuilder;
import net.dshbwlto.createbionics.Util.BionicsEntityDataSerializers;
import net.dshbwlto.createbionics.Util.BionicsMathUtil;
import net.dshbwlto.createbionics.entity.api.AbstractRobot;
import net.dshbwlto.createbionics.entity.api.part.BionicsPartEntity;
import net.dshbwlto.createbionics.entity.api.part.BionicsTailPartEntity;
import net.dshbwlto.createbionics.entity.api.tail.AbstractTailHandler;
import net.dshbwlto.createbionics.entity.api.tail.HorizontalSwingingTailHandler;
import net.dshbwlto.createbionics.entity.client.RobotVariant;
import net.dshbwlto.createbionics.item.BionicsItems;
import net.dshbwlto.createbionics.sound.BionicsSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.entity.PartEntity;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class RepleteEntity extends AbstractRobot implements MenuProvider {
    public final AnimationState idleAnimationState = new AnimationState();
    public int idleAnimationTimeout = 0;
    public int countdown = 0;
    public float fluidHeight = 0;
    public HorizontalSwingingTailHandler tailHandler;

    public boolean isInPonderScene = false;
    public boolean showleg1L;
    public boolean showleg1R;
    public boolean showleg2L;
    public boolean showleg2R;
    public boolean showleg3L;
    public boolean showleg3R;
    public boolean showPump;
    public boolean showTank;
    public boolean showTankSingle;
    public boolean showTankBottom;
    public boolean showTank3;
    public boolean showTank4;
    public boolean showTank5;
    public boolean showTankTop;
    public boolean showTankCap;
    public boolean animateWalk = false;
    public int ponderTankOffset = 0;
    public FluidStack ponderFluidStack = new FluidStack(Fluids.LAVA, 0);

    public BionicsTailPartEntity tank;
    public BionicsTailPartEntity leg_l1;
    public BionicsTailPartEntity leg_r1;
    public BionicsTailPartEntity leg_l2;
    public BionicsTailPartEntity leg_r2;
    public BionicsTailPartEntity leg_l3;
    public BionicsTailPartEntity leg_r3;
    public final BionicsTailPartEntity[] allParts;

    public static final EntityDataAccessor<FluidStack> TANK_FLUID =
            SynchedEntityData.defineId(RepleteEntity.class, BionicsEntityDataSerializers.FLUID_STACK.get());

    public static final EntityDataAccessor<Float> Y =
            SynchedEntityData.defineId(RepleteEntity.class, EntityDataSerializers.FLOAT);
    public float getYOffs() {
        return entityData.get(Y);
    }
    public void setYOffs(float y) {
        entityData.set(Y, y);
    }

    public final AnimationState sitDownAnimationState = new AnimationState();
    public final AnimationState sitPoseAnimationState = new AnimationState();
    public final AnimationState sitUpAnimationState = new AnimationState();

    public RepleteEntity(EntityType entityType, Level level) {
        super(entityType, level);
        this.tailHandler = new HorizontalSwingingTailHandler(this, 1, 1, 1, 1);
        this.tank = new BionicsTailPartEntity(this, this, 2.2f, 5.2f) {
            @Override
            public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
                RepleteEntity.buildTooltipComponent((RepleteEntity) getParent(), tooltip);
                return true;
            }

            @Override
            public ItemStack getPickResult() {
                return new ItemStack(AllBlocks.FLUID_TANK);
            }
        };
        this.leg_l1 = new BionicsTailPartEntity(this, this, 0, 0) {
            @Override
            public boolean canBeCollidedWith() {
                return false;
            }
        };
        this.leg_r1 = new BionicsTailPartEntity(this, this, 0, 0) {
            @Override
            public boolean canBeCollidedWith() {
                return false;
            }
        };
        this.leg_l2 = new BionicsTailPartEntity(this, this, 0, 0) {
            @Override
            public boolean canBeCollidedWith() {
                return false;
            }
        };
        this.leg_r2 = new BionicsTailPartEntity(this, this, 0, 0) {
            @Override
            public boolean canBeCollidedWith() {
                return false;
            }
        };
        this.leg_l3 = new BionicsTailPartEntity(this, this, 0, 0) {
            @Override
            public boolean canBeCollidedWith() {
                return false;
            }
        };
        this.leg_r3 = new BionicsTailPartEntity(this, this, 0, 0) {
            @Override
            public boolean canBeCollidedWith() {
                return false;
            }
        };
        this.allParts = new BionicsTailPartEntity[] {tank, leg_l1, leg_r1, leg_l2, leg_r2, leg_l3, leg_r3};
        this.setPathfindingMalus(PathType.LAVA, 0.0f);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new FollowOwnerGoal(this, 1.0d, 15, 7) {
            @Override
            public boolean canUse() {
                return super.canUse() && getCommand() == 0 && getAssembly() == 12 && getFuel() > 0;
            }
        });
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0D) {
            @Override
            public boolean canUse() {
                return super.canUse() && getAssembly() == 12 && getFuel() > 0;
            }
        });
    }

    @Override
    public boolean shouldTryTeleportToOwner() {
        if (isTame()) {
            return distanceTo(Objects.requireNonNull(getOwner())) > 30;
        }
        return super.shouldTryTeleportToOwner();
    }

    @Override
    public boolean canBeCollidedWith() {
        return getFuel() == 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 50D)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 2f)
                .add(Attributes.FOLLOW_RANGE, 50D);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Override
    public @Nullable ItemStack getPickResult() {
        return BionicsItems.REPLETE_BODY.asStack();
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return BionicsSounds.REPLETE_DAMAGE_3.get();
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource damageSource) {
        if (getFuel() > 0) {
            if (random.nextFloat() > 0.6) {
                return BionicsSounds.REPLETE_DAMAGE_1.get();
            } else if (random.nextFloat() > 0.3) {
                return BionicsSounds.REPLETE_DAMAGE_2.get();
            } else {
                return BionicsSounds.REPLETE_DAMAGE_3.get();
            }
        } else {
            return SoundEvents.COPPER_BREAK;
        }
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        if (getFuel() > 0) {
            if (random.nextFloat() > 0.2) {
                return BionicsSounds.REPLETE_IDLE_1.get();
            } else if (random.nextFloat() > 0.4) {
                return BionicsSounds.REPLETE_IDLE_2.get();
            } else if (random.nextFloat() > 0.6) {
                return BionicsSounds.REPLETE_IDLE_3.get();
            } else if (random.nextFloat() > 0.8) {
                return BionicsSounds.REPLETE_IDLE_4.get();
            } else {
                return BionicsSounds.REPLETE_IDLE_5.get();
            }
        } else {
            return null;
        }
    }
    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource damageSource, boolean recentlyHit) {
        spawnAtLocation(canDrop(getAssembly(), 0, BionicsItems.REPLETE_BODY.get()));
        spawnAtLocation(canDrop(getAssembly(), 1, BionicsItems.REPLETE_LEG.get()));
        spawnAtLocation(canDrop(getAssembly(), 2, BionicsItems.REPLETE_LEG.get()));
        spawnAtLocation(canDrop(getAssembly(), 3, BionicsItems.REPLETE_LEG.get()));
        spawnAtLocation(canDrop(getAssembly(), 4, BionicsItems.REPLETE_LEG.get()));
        spawnAtLocation(canDrop(getAssembly(), 5, BionicsItems.REPLETE_LEG.get()));
        spawnAtLocation(canDrop(getAssembly(), 6, BionicsItems.REPLETE_LEG.get()));
        spawnAtLocation(canDrop(getAssembly(), 7, AllBlocks.MECHANICAL_PUMP.asItem()));
        spawnAtLocation(canDrop(getAssembly(), 8, AllBlocks.FLUID_TANK.asItem()));
        spawnAtLocation(canDrop(getAssembly(), 9, AllBlocks.FLUID_TANK.asItem()));
        spawnAtLocation(canDrop(getAssembly(), 10, AllBlocks.FLUID_TANK.asItem()));
        spawnAtLocation(canDrop(getAssembly(), 11, AllBlocks.FLUID_TANK.asItem()));
        spawnAtLocation(canDrop(getAssembly(), 12, AllBlocks.FLUID_TANK.asItem()));
        if (getVariant() != RobotVariant.COPPER) {
            dropIngot();
        }
    }

    public void aiStep() {
        if (isFueled() && this.level().isClientSide) {
            for (int i = 0; i < 1; ++i) {
                this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX((double) 0.5F), this.getRandomY(), this.getRandomZ((double) 0.5F), (double) 0.0F, (double) 0.0F, (double) 0.0F);
            }
        }

        //absorb matching fluids
        if (!getSynchedFluid().isEmpty() && getSynchedFluid().getAmount() <= 159000) {
            for (int i = 1; i < 7; i++) {
                AABB aabb = allParts[i].getBoundingBox().inflate(1);
                for (BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
                    BlockState blockstate = this.level().getBlockState(blockpos);
                    FluidState fluidState = blockstate.getFluidState();
                    Fluid fluid = fluidState.getType();
                    FluidStack fluidStack = new FluidStack(getSynchedFluid().getFluid(), 1000);
                    if (getSynchedFluid().getFluid() == fluid) {
                        level().setBlock(blockpos, Blocks.AIR.defaultBlockState(), 11);
                        FLUID_TANK.fill(fluidStack, IFluidHandler.FluidAction.EXECUTE);
                        playSound(SoundEvents.BUCKET_FILL);
                    }
                }
            }
        }

        super.aiStep();
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    /* ANIMATIONS */
    private void setupAnimationStates() {
        int i = animateWalk ? 80 : 60;
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = i;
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
    }

    public boolean isInPoseTransition() {
        long i = this.getPoseTime();
        return i < (long) (this.isSitting() ? 40 : 52);
    }

    public long getPoseTime() {
        return this.level().getGameTime() - Math.abs(this.entityData.get(LAST_POSE_CHANGE_TICK));
    }

    private void resetLastPoseChangeTickToFullStand(long lastPoseChangedTick) {
        this.resetLastPoseChangeTick(Math.max(0L, lastPoseChangedTick - 52L - 1L));
    }

    @Override
    public void tick() {
        super.tick();
        tailHandler.tailTick(getYRot(), getXRot());
        tickMultipart();

        Player player = level().getNearestPlayer(this, 100);
        if (player != null) {
            //player.displayClientMessage(Component.literal("" + (Math.pow((BionicsMathUtil.groundOffset(this, leg_l1, -1, 1) * 4.5), 2)) * Mth.PI / 180), true);
        }

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }

        if (!isSitting() && !isPassenger() && getFuel() > 0) {
            setFuel(getFuel() - 1);
        }

        if (!isSitting() && !isPassenger()) {
            if (getFuel() > 0) {
                setFuel(getFuel() - 1);
            }
        }

        if (countdown > 0) {
            countdown = countdown - 1;
        }
    }

    //PARTS

    public void tickMultipart() {
        Vec3[] avector3d = new Vec3[this.allParts.length];
        for (int j = 0; j < this.allParts.length; ++j) {
            avector3d[j] = new Vec3(this.allParts[j].getX(), this.allParts[j].getY(), this.allParts[j].getZ());
        }

        this.tank.setToTransformation(new Vec3(0, 58/16f - getYOffs(), -14/16f), 0, tailHandler.yRot);
        this.leg_l1.setToTransformation(new Vec3(2.2f, -0.5f, 2.5f), 0, tailHandler.yRot);
        this.leg_r1.setToTransformation(new Vec3(-2.2f, -0.5f, 2.5f), 0, tailHandler.yRot);
        this.leg_l2.setToTransformation(new Vec3(2.3f, -0.5f, 1), 0, tailHandler.yRot);
        this.leg_r2.setToTransformation(new Vec3(-2.3f, -0.5f, 1), 0, tailHandler.yRot);
        this.leg_l3.setToTransformation(new Vec3(3, -0.5f, -1.9f), 0, tailHandler.yRot);
        this.leg_r3.setToTransformation(new Vec3(-3, -0.5f, -1.9f), 0, tailHandler.yRot);

        for (int l = 0; l < this.allParts.length; ++l) {
            this.allParts[l].xo = avector3d[l].x;
            this.allParts[l].yo = avector3d[l].y;
            this.allParts[l].zo = avector3d[l].z;
            this.allParts[l].xOld = avector3d[l].x;
            this.allParts[l].yOld = avector3d[l].y;
            this.allParts[l].zOld = avector3d[l].z;
        }
    }

    /* RIGHT CLICKING */
    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (!isTame() && itemStack.isEmpty()) {
            if (this.level().isClientSide()) {
                return InteractionResult.SUCCESS;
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

        if (itemStack.getCapability(Capabilities.FluidHandler.ITEM, null) != null) {
            if (hasFluidStackInHand(player, hand) && getFluid().getAmount() < 160000) {
                if (getAssembly() == 12) {
                    transferFluidToTank(player, hand);
                    if (this.level().isClientSide()) {
                        return InteractionResult.SUCCESS;
                    } else {
                        if (!player.getAbilities().instabuild) {
                            itemStack.shrink(1);
                        }
                        return InteractionResult.SUCCESS;
                    }
                } else {
                    player.displayClientMessage(Component.translatable("entity.createbionics.all.construction_warning"), true);
                }
            }
            if (hasFluidHandlerInHand(player, hand) && getFluid().getAmount() > 0 && getAssembly() == 12) {
                if (getAssembly() == 12) {
                    transferFluidFromTankToPlayer(player, hand);
                    if (this.level().isClientSide()) {
                        return InteractionResult.SUCCESS;
                    } else {
                        return InteractionResult.SUCCESS;
                    }
                } else {
                    player.displayClientMessage(Component.translatable("entity.createbionics.all.construction_warning"), true);
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.SUCCESS;
        }
        if (itemStack.is(ItemTags.CREEPER_DROP_MUSIC_DISCS)) {
            if (level().isClientSide) {
                return InteractionResult.SUCCESS;
            } else {
                itemStack.shrink(1);
                player.addItem(new ItemStack(BionicsItems.WALTZ_2_MUSIC_DISC.get()));
            }
        } else if ((itemStack.is(BionicsItems.ROBOT_BUILDER) || itemStack.is(getPart())) && getAssembly() < 12) {
            setAssembly(getAssembly() + 1);
            if (!itemStack.is(BionicsItems.ROBOT_BUILDER.get())) {
                itemStack.shrink(1);
            }
            playSound(SoundEvents.NETHERITE_BLOCK_PLACE);
            if (getAssembly() < 12) {
                player.displayClientMessage(Component.translatable("entity.createbionics.all.assembly", getPart().getDescription().getString()), true);
            }
            return InteractionResult.CONSUME;
        } else if (itemStack.is(Items.COPPER_INGOT) && getHealth() < getMaxHealth()) {
            if (level().isClientSide) {
                return InteractionResult.SUCCESS;
            } else {
                if (!player.getAbilities().instabuild) {
                    itemStack.shrink(1);
                }
            }
            heal(10);
            makeSound(SoundEvents.SMITHING_TABLE_USE);
            return InteractionResult.CONSUME;
        } else if (itemStack.is(AllItems.BRASS_INGOT)
                || itemStack.is(AllItems.ANDESITE_ALLOY)) {
            if (getVariant() != RobotVariant.COPPER) {
                dropIngot();
            }
            setTypeVariant(itemStack);
            if (level().isClientSide) {
                return InteractionResult.SUCCESS;
            } else {
                itemStack.shrink(1);
            }
        } else if (itemStack.is(Items.COAL) || itemStack.is(Items.CHARCOAL)) {
            setFuel(12000);
            if (!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }
            playSound(AllSoundEvents.BLAZE_MUNCH.getMainEvent());
            spawnFireParticles(false, 3);
            return InteractionResult.CONSUME;
        } else if (itemStack.is(AllItems.BLAZE_CAKE)) {
            setFuel(24000);
            if (!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }
            playSound(AllSoundEvents.BLAZE_MUNCH.getMainEvent());
            spawnFireParticles(true, 3);
            return InteractionResult.CONSUME;
        } else if (itemStack.is(AllItems.CREATIVE_BLAZE_CAKE)) {
            setFuel(getFuel() == -1 ? 24000 : -1);
            playSound(AllSoundEvents.BLAZE_MUNCH.getMainEvent());
            spawnFireParticles(true, 3);
            return InteractionResult.SUCCESS;
        } else if (itemStack.is(AllItems.WRENCH)) {
            if (!level().isClientSide) {
                if (getVariant() != RobotVariant.COPPER) {
                    dropIngot();
                    setVariant(RobotVariant.COPPER);
                } else if (getFluid().isEmpty() && getFluid().getAmount() == 0) {
                    if (getVariant() != RobotVariant.COPPER) {
                        dropIngot();
                        setVariant(RobotVariant.COPPER);
                    } else {
                        if (getAssembly() > 0) {
                            setAssembly(getAssembly() - 1);
                            spawnAtLocation(new ItemStack(getPart()));
                            setFuel(0);
                        } else {
                            spawnAtLocation(BionicsItems.REPLETE_BODY);
                            if (getVariant() != RobotVariant.COPPER) {
                                dropIngot();
                            }
                            remove(RemovalReason.DISCARDED);
                        }
                    }
                } else {
                    player.displayClientMessage(Component.translatable("entity.createbionics.all.empty_warning"), true);
                }
            }
            return InteractionResult.SUCCESS;
        } else {
            if (isOwnedBy(player) && itemStack.getCapability(Capabilities.FluidHandler.ITEM, null) == null) {
                updateCommand(player);
                if (getFuel() > 0 && getCommand() == 0 && random.nextFloat() < 0.001) {
                    playSound(BionicsSounds.GET_STICK_BUGGED.get());
                    countdown = 150;
                }
                return InteractionResult.SUCCESS;
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TANK_FLUID, FluidStack.EMPTY);
        builder.define(Y, 0f);
        builder.define(VARIANT, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        FLUID_TANK.writeToNBT(level().registryAccess(), compound);
        compound.putFloat("yOffs", this.entityData.get(Y));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        FLUID_TANK.readFromNBT(level().registryAccess(), compound);
        entityData.set(TANK_FLUID, FLUID_TANK.getFluid().copy());
        fluidHeight = getSynchedFluid().getAmount();
        entityData.set(Y, compound.getFloat("yOffs"));
    }

    //VARIANT//
    private void setTypeVariant(ItemStack itemStack) {
        if (itemStack.getItem() == Items.COPPER_INGOT && getVariant() != RobotVariant.COPPER) {
            setVariant(RobotVariant.COPPER);
        } else if (itemStack.is(AllItems.ANDESITE_ALLOY)
                && getVariant() != RobotVariant.ANDESITE) {
            setVariant(RobotVariant.ANDESITE);
        } else if (itemStack.is(AllItems.BRASS_INGOT)
                && getVariant() != RobotVariant.BRASS) {
            setVariant(RobotVariant.BRASS);
        }
    }
    private void dropIngot() {
        if (getVariant() == RobotVariant.BRASS) {
            spawnAtLocation(new ItemStack(AllItems.BRASS_INGOT.asItem()));
        } else if (getVariant() == RobotVariant.COPPER) {
            spawnAtLocation(new ItemStack(Items.COPPER_INGOT));
        } else if (getVariant() == RobotVariant.ANDESITE) {
            spawnAtLocation(new ItemStack(AllItems.ANDESITE_ALLOY.asItem()));
        }
    }
    private void setTypeVariant(int typeVariant) {
        this.entityData.set(VARIANT, typeVariant);
    }

    public int getTypeVariant() {
        return this.entityData.get(VARIANT);
    }

    public RobotVariant getVariant() {
        return RobotVariant.byId(this.getTypeVariant() & 255);
    }

    public void setVariant(RobotVariant variant) {
        this.entityData.set(VARIANT, variant.getId() & 255);
    }

    /*ASSEMBLY*/

    public Item getPart() {
        if (getAssembly() < 6) {
            return BionicsItems.REPLETE_LEG.get();
        } else if (getAssembly() == 6) {
            return AllBlocks.MECHANICAL_PUMP.asItem();
        } else if (getAssembly() > 6 && getAssembly() <= 12) {
            return AllBlocks.FLUID_TANK.asItem();
        } else {
            return null;
        }
    }

    /*FLUID*/

    public final FluidTank FLUID_TANK = createFluidTank();
    private FluidTank createFluidTank() {
        return new FluidTank(160000) {
            @Override
            public boolean isFluidValid(FluidStack stack) {
                return true;
            }

            @Override
            protected void onContentsChanged() {
                if (!level().isClientSide) {
                    entityData.set(TANK_FLUID, getFluid().copy());
                }
            }
        };

    }

    public FluidStack getSynchedFluid() {
        return entityData.get(TANK_FLUID);
    }

    public FluidStack getFluid() {
        return FLUID_TANK.getFluid();
    }

    public IFluidHandler getTank(@Nullable Direction direction) {
        return FLUID_TANK;
    }

    private boolean hasFluidStackInHand(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        return !itemStack.isEmpty()
                && itemStack.getCapability(Capabilities.FluidHandler.ITEM, null) != null
                && !itemStack.getCapability(Capabilities.FluidHandler.ITEM, null).getFluidInTank(0).isEmpty();
    }

    private void transferFluidFromTankToPlayer(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        FluidActionResult result = FluidUtil.tryFillContainer(itemStack, this.FLUID_TANK, Integer.MAX_VALUE, player, true);
        if (result.result != ItemStack.EMPTY) {
            if (!player.getAbilities().instabuild) {
                player.getItemInHand(hand).shrink(1);
                player.addItem(result.result);
            }
        }
    }

    public void transferFluidToTank(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        FluidActionResult result = FluidUtil.tryEmptyContainer(itemStack, this.FLUID_TANK, Integer.MAX_VALUE, player, true);
        if(result.result != ItemStack.EMPTY) {
            if (!player.getAbilities().instabuild) {
                player.getItemInHand(hand).shrink(1);
                player.addItem(result.result);
            }
        }
    }
    private boolean hasFluidHandlerInHand(Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        return !itemStack.isEmpty()
                && itemStack.getCapability(Capabilities.FluidHandler.ITEM, null) != null
                && (itemStack.getCapability(Capabilities.FluidHandler.ITEM, null).getFluidInTank(0).isEmpty() ||
                FluidUtil.tryFluidTransfer(itemStack.getCapability(Capabilities.FluidHandler.ITEM, null),
                        FLUID_TANK, Integer.MAX_VALUE, false) != FluidStack.EMPTY);
    }
    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return null;
    }

    @Override
    public boolean containedFluidTooltip(List<Component> tooltip, boolean isPlayerSneaking, IFluidHandler handler) {
        tooltip.add(Component.literal("    ").append(Component.translatable("createbionics.gui.goggles.entity")));

        tooltip.add(Component.literal("    ")
                .append(Component.translatable("entity.createbionics.tooltip.variant")
                        .append(Component.translatable("entity.createbionics.tooltip.variant_" + getTypeVariant())
                                .setStyle(Style.EMPTY.withColor(variantColor(getTypeVariant()))))));

        tooltip.add(Component.literal("    ")
                .append(Component.translatable("entity.createbionics.tooltip.fuel")
                        .append(getFuel() == 24001 ? Component.translatable("entity.createbionics.tooltip.infinite")
                            .getString() : BionicsMathUtil.ticksToMinutes(getFuel())).setStyle(Style.EMPTY.withColor(fuelColor(getFuel())))));

        return super.containedFluidTooltip(tooltip, isPlayerSneaking, handler);
    }

    public static void buildTooltipComponent(RepleteEntity entity, List<Component> tooltip) {
        LangBuilder mb = CreateLang.translate("generic.unit.millibuckets");

        tooltip.add(Component.literal("    ").append(Component.translatable("createbionics.gui.goggles.entity")));

        tooltip.add(Component.literal("     ")
                .append(Component.translatable("entity.createbionics.tooltip.variant")
                        .append(Component.translatable("entity.createbionics.tooltip.variant_" + entity.getTypeVariant())
                                .setStyle(Style.EMPTY.withColor(entity.variantColor(entity.getTypeVariant()))))));

        tooltip.add(Component.literal("     ")
                .append(Component.translatable("entity.createbionics.tooltip.fuel")
                        .append(entity.getFuel() == 24001 ? Component.translatable("entity.createbionics.tooltip.infinite")
                                .getString() : BionicsMathUtil.ticksToMinutes(entity.getFuel())).setStyle(Style.EMPTY.withColor(entity.fuelColor(entity.getFuel())))));

        tooltip.add(Component.literal("    ")
                .append(Component.translatable("create.gui.goggles.fluid_container")));

        if (entity.getSynchedFluid().isEmpty()) {
            CreateLang.translate("gui.goggles.fluid_container.capacity")
                    .add(CreateLang.number(entity.FLUID_TANK.getTankCapacity(0))
                            .add(mb)
                            .style(ChatFormatting.GOLD))
                    .style(ChatFormatting.GRAY)
                    .forGoggles(tooltip, 1);
        } else {
            FluidStack fluidStack = entity.getSynchedFluid();

            CreateLang.fluidName(fluidStack)
                    .style(ChatFormatting.GRAY)
                    .forGoggles(tooltip, 1);

            CreateLang.builder()
                    .add(CreateLang.number(fluidStack.getAmount())
                            .add(mb)
                            .style(ChatFormatting.GOLD))
                    .text(ChatFormatting.GRAY, " / ")
                    .add(CreateLang.number(entity.FLUID_TANK.getTankCapacity(1))
                            .add(mb)
                            .style(ChatFormatting.DARK_GRAY))
                    .forGoggles(tooltip, 1);
        }
    }

    @Override
    public PartEntity<?>[] getParts() {
        return allParts;
    }

    @Override
    public boolean isMultipartEntity() {
        return true;
    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        buildTooltipComponent(this, tooltip);
        return true;
    }
}
