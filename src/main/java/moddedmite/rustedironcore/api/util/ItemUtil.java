package moddedmite.rustedironcore.api.util;

import net.minecraft.src.Item;
import net.minecraft.ItemNugget;
import net.minecraft.src.Material;

public class ItemUtil {
    public static ItemNugget getNuggetForMaterial(Material material) {
        return Item.adamantiumNugget.getForMaterial(material);
    }
}
