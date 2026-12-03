
package net.dshbwlto.createbionics.item.custom;

import net.dshbwlto.createbionics.entity.client.RobotVariant;
import net.dshbwlto.createbionics.entity.custom.OxhaulerEntity;
import net.dshbwlto.createbionics.item.api.RobotSpawnerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class OxhaulerMiddleItem extends RobotSpawnerItem {

    public EntityType type;

    public OxhaulerMiddleItem(EntityType defaultType, Properties properties) {
        super(defaultType, properties);
        this.type = defaultType;
    }

    @Override
    public void spawnEntity(Level level, BlockPos blockPos, InteractionHand hand, Player player) {
        ItemStack stack = player.getItemInHand(InteractionHand.MAIN_HAND);

        OxhaulerEntity oxhaulerEntity = new OxhaulerEntity(type, level);
        oxhaulerEntity.setPos(blockPos.getCenter().add(0, -0.5f, 0));
        oxhaulerEntity.showRear = true;
        oxhaulerEntity.showFront = true;
        oxhaulerEntity.showHead = true;
        oxhaulerEntity.setVariant(RobotVariant.BRASS);
        level.addFreshEntity(oxhaulerEntity);
        player.displayClientMessage(Component.translatable("entity.createbionics.all.assembly").append(Component.translatable("item.createbionics.oxhauler_rear_item")), true);
    }
}
