package com.inf1nlty.soulforgecore.mixin.creativetab;

import com.inf1nlty.soulforgecore.api.extension.creativetab.ICreativeTabs;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.src.CreativeTabs;
import net.minecraft.src.EnumEnchantmentType;
import net.minecraft.src.Item;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

import java.util.List;

@Mixin(CreativeTabs.class)
public class CreativeTabsMixin implements ICreativeTabs {

    @Shadow @Final @Mutable public static CreativeTabs[] creativeTabArray;
    @Shadow @Final private int tabIndex;
    @Shadow @Final private String tabLabel;

    @Redirect(method = "<init>", at = @At(value = "FIELD", target = "Lnet/minecraft/src/CreativeTabs;creativeTabArray:[Lnet/minecraft/src/CreativeTabs;", opcode = Opcodes.GETSTATIC))
    private CreativeTabs[] redirectInit(@Local(argsOnly = true) int par1) {
        return new CreativeTabs[1024];
    }

    /**
     * @author Inf1nlty
     * @reason Remap tab column calculation so extended creative tabs paginate correctly.
     */
    @Overwrite
    public int getTabColumn() {
        if (tabIndex > 11) {
            return ((tabIndex - 12) % 10) % 5;
        }
        return this.tabIndex % 6;
    }

    /**
     * @author Inf1nlty
     * @reason Remap first-row check so extended creative tabs render in custom paged rows.
     */
    @Overwrite
    public boolean isTabInFirstRow() {
        if (tabIndex > 11) {
            return ((tabIndex - 12) % 10) < 5;
        }
        return this.tabIndex < 6;
    }

    /**
     * @author Inf1nlty
     * @reason Keep item population compatible with extended tabs while matching BTW enchantment-book flow.
     */
    @Overwrite
    public void displayAllReleventItems(List par1List) {
        CreativeTabs self = (CreativeTabs) (Object) this;
        Item[] itemsList = Item.itemsList;
        for (Item item : itemsList) {
            if (item == null) {
                continue;
            }

            if (item.getCreativeTab() == self) {
                item.getSubItems(item.itemID, self, par1List);
            }
        }

        EnumEnchantmentType[] enchantmentTypes = this.func_111225_m();
        if (enchantmentTypes != null) {
            this.addEnchantmentBooksToList(par1List, enchantmentTypes);
        }
    }

    @Unique
    @Override
    public int getTabPage() {
        if (tabIndex > 11) {
            return ((tabIndex - 12) / 10) + 1;
        }
        return 0;
    }

    @Unique
    @Override
    public boolean hasSearchBar() {
        return tabIndex == CreativeTabs.tabAllSearch.getTabIndex();
    }


    @Shadow
    public Item getTabIconItem() {
        return null;
    }
    @Shadow
    public EnumEnchantmentType[] func_111225_m() {
        return null;
    }
    @Shadow
    public void addEnchantmentBooksToList(List par1List, EnumEnchantmentType... par2ArrayOfEnumEnchantmentType) {
    }

}
