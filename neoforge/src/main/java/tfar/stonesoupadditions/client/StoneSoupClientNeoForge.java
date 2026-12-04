package tfar.stonesoupadditions.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;
import tfar.stonesoupadditions.Constants;
import tfar.stonesoupadditions.CustomEnums;
import tfar.stonesoupadditions.SSAMenuTypesNeoForge;
import tfar.stonesoupadditions.StoneSoupAdditionsNeoForge;
import tfar.stonesoupadditions.init.SSABlocks;
import tfar.stonesoupadditions.init.SSAEntityTypes;
import tfar.stonesoupadditions.init.SSAItems;
import tfar.stonesoupadditions.item.GS04Item;
import tfar.stonesoupadditions.item.HallowedFragmentItem;
import tfar.stonesoupadditions.network.server.C2SUpdateClientControlsPacket;
import tfar.stonesoupadditions.platform.Services;

@Mod(value = Constants.MOD_ID,dist = Dist.CLIENT)
public class StoneSoupClientNeoForge {
    public StoneSoupClientNeoForge(IEventBus bus) {
        bus.addListener(this::models);
        bus.addListener(this::screens);
        bus.addListener(this::clientExtensions);
        bus.addListener(this::clientSetup);
        NeoForge.EVENT_BUS.addListener(this::clientTick);
        NeoForge.EVENT_BUS.addListener(this::inputs);
    }

    void inputs(MovementInputUpdateEvent event) {
        Input input = event.getInput();
        Player player = event.getEntity();
        if (StoneSoupAdditionsNeoForge.isHooked(player)) {
            input.jumping = input.up = input.down = input.left = input.right= false;
            input.forwardImpulse = input.leftImpulse = 0;
        }
    }

    void clientSetup(FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(SSABlocks.HEART_OF_FIRE, RenderType.cutout());
        /*event.enqueueWork(() -> {
            DynamicLightHandlers.registerDynamicLightHandler(EntityType.PLAYER, player -> {
                return 15;
            });
        });*/
    }

    void clientTick(ClientTickEvent.Pre event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            Options options = Minecraft.getInstance().options;
            Services.PLATFORM.sendToServer(new C2SUpdateClientControlsPacket(options.keyAttack.isDown(), options.keyUse.isDown()));
        }
    }

    void models(final EntityRenderersEvent.RegisterRenderers event) {
        EntityRenderers.register(SSAEntityTypes.STILE,c -> new StileRenderer(c,SSAEntityTypes.STILE));
        EntityRenderers.register(SSAEntityTypes.LUSH_SCEPTER_HOOK, NoopRenderer::new);
    }

    void clientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {

            GeoItemRenderer<GS04Item> renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new GeoItemRenderer<>(SSAItems.GS_04);
                    renderer.addRenderLayer(new AutoGlowingGeoLayer<>(renderer));
                }
                return renderer;
            }
        }, SSAItems.GS_04);

        event.registerItem(new IClientItemExtensions() {

            GeoItemRenderer<HallowedFragmentItem> renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new GeoItemRenderer<>(SSAItems.HALLOWED_FRAGMENT);
                    renderer.addRenderLayer(new AutoGlowingGeoLayer<>(renderer));
                }
                return renderer;
            }

            @Override
            public HumanoidModel.@Nullable ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) {
                return CustomEnums.CUSTOM_ARM_POSE.getValue();
            }
        }, SSAItems.HALLOWED_FRAGMENT);
    }

    void screens(RegisterMenuScreensEvent event) {
        MenuScreens.register(SSAMenuTypesNeoForge.STILE_CURIOS,StileCurioScreen::new);
    }
}
