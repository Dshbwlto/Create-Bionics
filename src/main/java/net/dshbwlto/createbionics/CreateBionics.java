package net.dshbwlto.createbionics;

import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper;
import net.dshbwlto.createbionics.Util.BionicsEntityDataSerializers;
import net.dshbwlto.createbionics.Util.BionicsNetworking;
import net.dshbwlto.createbionics.Util.BionicsPartialModels;
import net.dshbwlto.createbionics.Util.BionicsDataComponentTypes;
import net.dshbwlto.createbionics.entity.BionicsEntities;
import net.dshbwlto.createbionics.entity.client.anole.AnoleRenderer;
import net.dshbwlto.createbionics.entity.client.matchbox.MatchboxRenderer;
import net.dshbwlto.createbionics.entity.client.organ.OrganRenderer;
import net.dshbwlto.createbionics.entity.client.oxhauler.OxhaulerRenderer;
import net.dshbwlto.createbionics.entity.client.replete.RepleteRenderer;
import net.dshbwlto.createbionics.entity.client.seeker.SeekerRenderer;
import net.dshbwlto.createbionics.item.BionicsItems;
import net.dshbwlto.createbionics.registry.custom.BionicsRegistrate;
import net.dshbwlto.createbionics.screen.BionicsMenuTypes;
import net.dshbwlto.createbionics.screen.custom.OxhaulerScreen;
import net.dshbwlto.createbionics.sound.BionicsSounds;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.ItemLike;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateBionics.MOD_ID)
public class CreateBionics {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "createbionics";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final BionicsRegistrate REGISTRATE = (BionicsRegistrate) BionicsRegistrate.create(CreateBionics.MOD_ID)
            .defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
            .setTooltipModifierFactory(item ->
                    new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                            .andThen(TooltipModifier.mapNull(KineticStats.create(item))));

    static {
        REGISTRATE.setTooltipModifierFactory(item -> new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                .andThen(TooltipModifier.mapNull(KineticStats.create(item))));
    }

    public static final BionicsClientConfig CLIENT_CONFIG;
    public static final ModConfigSpec CLIENT_CONFIG_SPEC;

    static {
        final Pair<BionicsClientConfig, ModConfigSpec> clientPair = new ModConfigSpec.Builder()
                .configure(BionicsClientConfig::new);
        CLIENT_CONFIG = clientPair.getLeft();
        CLIENT_CONFIG_SPEC = clientPair.getRight();
    }

    private static final ItemLike[] excludedItemsList = new ItemLike[]{
            BionicsItems.INVENTORY_PREVIEW,
            BionicsItems.ORGAN_MIDDLE,
            BionicsItems.ORGAN_FOOT,
            BionicsItems.ORGAN_TAIL_BASE,
            BionicsItems.ORGAN_TAIL_END,
            BionicsItems.ORGAN_CHEST,
            BionicsItems.ORGAN_NECK,
            BionicsItems.ORGAN_HEAD,
            BionicsItems.HEADSET,
    };

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register(MOD_ID, () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
            .icon(() -> BionicsItems.INVENTORY_PREVIEW.asItem().getDefaultInstance())
            .title(Component.translatable("itemGroup.createbionics.create_bionics_tab"))
            .displayItems((itemDisplayParameters, output) ->
                    REGISTRATE.getAll(Registries.ITEM).forEach((item -> {
                for (ItemLike excluded : excludedItemsList) {
                    if (item.is(excluded.asItem())) {
                        return;
                    }
                }
                output.accept(item.get());
                //output.accept(BionicsBlocks.DEPTH_BELL_BLOCK);
            })))
            .build());
    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.

    public static String[] DEV_USERNAMES;

    public CreateBionics(IEventBus modEventBus, ModContainer modContainer) {
        REGISTRATE.registerEventListeners(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.CLIENT, CLIENT_CONFIG_SPEC, "createbionics-client.toml");

        modEventBus.addListener(this::commonSetup);

        BionicsItems.register();

        BionicsSounds.register(modEventBus);

        BionicsEntities.register(modEventBus);

        BionicsMenuTypes.register(modEventBus);

        BionicsDataComponentTypes.register(modEventBus);

        BionicsEntityDataSerializers.SERIALIZERS.register(modEventBus);

        modEventBus.addListener(BionicsNetworking::register);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        this.DEV_USERNAMES = new String[]{"Dshbwlto", "ilikefrogs31"};

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");
    }

    public static void sendMSGToServer(net.minecraft.network.protocol.common.custom.CustomPacketPayload message) {
        PacketDistributor.sendToServer(message);
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }
    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
    public static BionicsRegistrate registrate() {
        return REGISTRATE;
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

            EntityRenderers.register(BionicsEntities.ANOLE.get(), AnoleRenderer::new);
            EntityRenderers.register(BionicsEntities.OXHAULER.get(), OxhaulerRenderer::new);
            EntityRenderers.register(BionicsEntities.REPLETE.get(), RepleteRenderer::new);
            EntityRenderers.register(BionicsEntities.SEEKER.get(), SeekerRenderer::new);
            EntityRenderers.register(BionicsEntities.MATCHBOX.get(), MatchboxRenderer::new);
            EntityRenderers.register(BionicsEntities.ORGAN.get(), OrganRenderer::new);

            BionicsPartialModels.init();
        }

        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(BionicsMenuTypes.OXHAULER_MENU.get(), OxhaulerScreen::new);
        }

        @SubscribeEvent
        public static void onClientExtensions(RegisterClientExtensionsEvent event) {
        }

        @SubscribeEvent
        public static void onClientTick(ClientTickEvent.Pre event) {
            ChorDataMathUtil.tick();
        }
    }

    public static boolean isDevUsername(String username) {
        for (String devUsername : DEV_USERNAMES) {
            if (username.equals(devUsername))
                return true;
        }
        return false;
    }
}

