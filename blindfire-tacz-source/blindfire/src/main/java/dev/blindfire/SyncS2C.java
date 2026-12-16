package dev.blindfire;

import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

/** Server -> clients: a player's blind-fire state, so everyone sees the pose. */
public record SyncS2C(int entityId, boolean active) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(entityId);
        buf.writeBoolean(active);
    }

    public static SyncS2C decode(FriendlyByteBuf buf) {
        return new SyncS2C(buf.readVarInt(), buf.readBoolean());
    }

    public void handle(Supplier<NetworkEvent.Context> sup) {
        NetworkEvent.Context ctx = sup.get();
        ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> BlindFireState.set(entityId, active)));
        ctx.setPacketHandled(true);
    }
}
