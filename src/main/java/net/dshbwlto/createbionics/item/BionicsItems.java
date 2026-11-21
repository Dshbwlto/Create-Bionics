
package net.dshbwlto.createbionics.item;

import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.createmod.catnip.lang.FontHelper;
import net.dshbwlto.createbionics.CreateBionics;
import net.dshbwlto.createbionics.entity.BionicsEntities;
import net.dshbwlto.createbionics.item.api.DevRenderedItem;
import net.dshbwlto.createbionics.item.client.HeadsetModel;
import net.dshbwlto.createbionics.item.custom.*;
import net.dshbwlto.createbionics.registry.custom.BionicsRegistrate;
import net.dshbwlto.createbionics.sound.BionicsSounds;
import net.minecraft.world.item.*;

public class BionicsItems {
    public static final BionicsRegistrate REGISTRATE = CreateBionics.registrate();
    static {
        REGISTRATE.setTooltipModifierFactory(item ->
                new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                        .andThen(TooltipModifier.mapNull(KineticStats.create(item)))
        );
    }

    public static final ItemEntry<RobotBuilderItem> ROBOT_BUILDER = REGISTRATE.item("robot_builder", RobotBuilderItem::new)
            .properties(properties -> properties.stacksTo(1)).register();

    public static final ItemEntry<HeadsetItem> HEADSET = REGISTRATE.item("headset", HeadsetItem::new)
            .properties(p -> p.stacksTo(1))
            .onRegister(CreateRegistrate.itemModel(() -> HeadsetModel::new))
            .lang("Robot Headset")
            .register();

    public static final ItemEntry<AnoleItem> ANOLE = REGISTRATE.item("anole_item",
            properties -> new AnoleItem(BionicsEntities.ANOLE.get(), properties.stacksTo(1))).register();

    public static final ItemEntry<SeekerItem> SEEKER = REGISTRATE.item("seeker_item",
            properties -> new SeekerItem(BionicsEntities.SEEKER.get(), properties.stacksTo(1))).register();

    public static final ItemEntry<MatchboxItem> MATCHBOX = REGISTRATE.item("matchbox_item",
            properties -> new MatchboxItem(BionicsEntities.MATCHBOX.get(), properties.stacksTo(1))).register();

    public static final ItemEntry<OxhaulerMiddleItem> OXHAULER_MIDDLE = REGISTRATE.item("oxhauler_middle_item",
            properties -> new OxhaulerMiddleItem(BionicsEntities.OXHAULER.get(), properties.stacksTo(1))).register();
    public static final ItemEntry<Item> OXHAULER_REAR = REGISTRATE.item("oxhauler_rear_item",
            Item::new).properties(properties -> properties.stacksTo(1)).register();
    public static final ItemEntry<Item> OXHAULER_FRONT = REGISTRATE.item("oxhauler_front_item",
            Item::new).properties(properties -> properties.stacksTo(1)).register();
    public static final ItemEntry<OxhaulerHeadItem> OXHAULER_HEAD = REGISTRATE.item("oxhauler_head_item",
            OxhaulerHeadItem::new).properties(properties -> properties.stacksTo(1)).register();

    public static final ItemEntry<RepleteBodyItem> REPLETE_BODY = REGISTRATE.item("replete_body_item",
            properties -> new RepleteBodyItem(BionicsEntities.REPLETE.get(), properties.stacksTo(1))).register();

    public static final ItemEntry<Item> REPLETE_LEG = REGISTRATE.item("replete_leg_item",
            Item::new).properties(properties -> properties.stacksTo(16)).register();

    public static final ItemEntry<OrganMiddleItem> ORGAN_MIDDLE = REGISTRATE.item("organ_middle_item",
            properties -> new OrganMiddleItem(BionicsEntities.ORGAN.get(), properties.stacksTo(1))).register();

    public static final ItemEntry<DevRenderedItem> ORGAN_FOOT = REGISTRATE.item("organ_foot_item", DevRenderedItem::new)
            .properties(properties -> properties.stacksTo(1)).register();
    public static final ItemEntry<DevRenderedItem> ORGAN_TAIL_BASE = REGISTRATE.item("organ_tail_base_item", DevRenderedItem::new)
            .properties(properties -> properties.stacksTo(1)).register();
    public static final ItemEntry<DevRenderedItem> ORGAN_TAIL_END = REGISTRATE.item("organ_tail_end_item", DevRenderedItem::new)
            .properties(properties -> properties.stacksTo(1)).register();
    public static final ItemEntry<OrganChestItem> ORGAN_CHEST = REGISTRATE.item("organ_chest_item", OrganChestItem::new)
            .properties(properties -> properties.stacksTo(1)).register();
    public static final ItemEntry<DevRenderedItem> ORGAN_NECK = REGISTRATE.item("organ_neck_item", DevRenderedItem::new)
            .properties(properties -> properties.stacksTo(1)).register();
    public static final ItemEntry<OrganHeadItem> ORGAN_HEAD = REGISTRATE.item("organ_head_item", OrganHeadItem::new)
            .properties(properties -> properties.stacksTo(1)).register();

    public static final ItemEntry<Item> OXHAULER_ENGINE = REGISTRATE.item("oxhauler_engine_item",
            Item::new).properties(properties -> properties.stacksTo(1)).register();

    public static final ItemEntry<Item> WALTZ_2_MUSIC_DISC = REGISTRATE.item("waltz_2_music_disc", Item::new)
            .properties(properties -> properties.jukeboxPlayable(BionicsSounds.WALTZ_2_KEY).rarity(Rarity.RARE).stacksTo(1)).register();

    public static final ItemEntry<Item> FUGUE_7_MUSIC_DISC = REGISTRATE.item("fugue_7_music_disc", Item::new)
            .properties(properties -> properties.jukeboxPlayable(BionicsSounds.FUGUE_7_KEY).rarity(Rarity.RARE).stacksTo(1)).register();

    public static final ItemEntry<InventoryPreviewItem> INVENTORY_PREVIEW = REGISTRATE.item("inventory_preview", InventoryPreviewItem::new)
            .properties(properties -> properties.stacksTo(1)).register();

    public static void register() {

    }
}
