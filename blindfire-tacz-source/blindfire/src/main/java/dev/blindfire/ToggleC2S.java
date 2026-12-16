package dev.blindfire;

import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

/** Client -> server: the player entered or left blind-fire stance. */
public record ToggleC2S(boolean active) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(active);
    }

    public static ToggleC2S decode(FriendlyByteBuf buf) {
        return new ToggleC2S(buf.readBoolean());
    }

    public void handle(Supplier<NetworkEvent.Context> sup) {
        NetworkEvent.Context ctx = sup.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player == null) return;
            Network.CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> player),
                    new SyncS2C(player.getId(), active));
        });
        ctx.setPacketHandled(true);
    }
}
