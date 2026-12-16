package dev.blindfire;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class Network {
    private static final String VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(BlindFireMod.MODID, "main"),
            () -> VERSION, VERSION::equals, VERSION::equals);

    private Network() {}

    public static void init() {
        int id = 0;
        CHANNEL.registerMessage(id++, ToggleC2S.class, ToggleC2S::encode, ToggleC2S::decode, ToggleC2S::handle);
        CHANNEL.registerMessage(id++, SyncS2C.class, SyncS2C::encode, SyncS2C::decode, SyncS2C::handle);
    }
}
