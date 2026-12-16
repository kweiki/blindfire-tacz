package dev.blindfire;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

/** Client-side record of which players (by entity id) are in blind-fire stance. */
public final class BlindFireState {
    private static final Set<Integer> ACTIVE = ConcurrentHashMap.newKeySet();

    private BlindFireState() {}

    public static void set(int entityId, boolean active) {
        if (active) ACTIVE.add(entityId); else ACTIVE.remove(entityId);
    }

    public static boolean has(int entityId) {
        return ACTIVE.contains(entityId);
    }

    public static void clear() {
        ACTIVE.clear();
    }

    /** True for TaCZ gun items (namespace "tacz", path containing "gun"). */
    public static boolean isGun(ItemStack stack) {
        if (stack.isEmpty()) return false;
        ResourceLocation key = ForgeRegistries.ITEMS.getKey(stack.getItem());
        return key != null && key.getNamespace().equals("tacz") && key.getPath().contains("gun");
    }

    public static boolean isPosing(Player player) {
        return has(player.getId()) && isGun(player.getMainHandItem());
    }
}
