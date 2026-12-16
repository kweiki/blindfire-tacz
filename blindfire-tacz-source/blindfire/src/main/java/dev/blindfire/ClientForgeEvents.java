package dev.blindfire;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BlindFireMod.MODID, value = Dist.CLIENT)
public final class ClientForgeEvents {
    /** First-person offsets (tune to taste): lifts the gun up and a little forward/right. */
    private static final double FP_X = 0.05;
    private static final double FP_Y = 0.55;
    private static final double FP_Z = -0.05;

    private ClientForgeEvents() {}

    private static void setActive(LocalPlayer player, boolean active) {
        BlindFireState.set(player.getId(), active);
        Network.CHANNEL.sendToServer(new ToggleC2S(active));
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        while (ClientModEvents.TOGGLE.consumeClick()) {
            boolean now = !BlindFireState.has(player.getId());
            if (now && !BlindFireState.isGun(player.getMainHandItem())) continue;
            setActive(player, now);
        }

        if (BlindFireState.has(player.getId())) {
            if (!player.isAlive() || player.isSwimming() || player.isFallFlying()
                    || !BlindFireState.isGun(player.getMainHandItem())) {
                setActive(player, false);
            } else if (player.isSprinting()) {
                player.setSprinting(false); // no sprinting while blind firing
            }
        }
    }

    @SubscribeEvent
    public static void onRenderHand(RenderHandEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || event.getHand() != InteractionHand.MAIN_HAND) return;
        if (!BlindFireState.isPosing(mc.player)) return;
        PoseStack pose = event.getPoseStack();
        pose.translate(FP_X, FP_Y, FP_Z);
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        BlindFireState.clear();
    }
}
