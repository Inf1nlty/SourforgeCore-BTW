package moddedmite.rustedironcore.api.event.listener;

import net.minecraft.src.ContainerEnchantment;
import net.minecraft.src.ItemStack;

import java.util.Random;

public interface IEnchantingListener {
    default int onMaxEnchantNumModify(Random random, ItemStack item_stack, int enchantment_levels, int original) {
        return original;
    }

    default int onEnchantLevelModify(ContainerEnchantment containerEnchantment, int slot_index, int original) {
        return original;
    }
}
