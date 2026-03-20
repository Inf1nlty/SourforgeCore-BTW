package com.inf1nlty.soulforgecore.api.extension.creativetab;

import net.minecraft.src.CreativeTabs;

import java.util.ArrayList;

public class SFCCreativeTabs extends CreativeTabs {

    public static final ArrayList<CreativeTabs> newCreativeTabArray = new ArrayList<>();

    private static int nextCreativeID = 12;

    public static int getNextCreativeID() {
        return nextCreativeID++;
    }

    public SFCCreativeTabs(String par2Str) {
        super(getNextCreativeID(), par2Str);
        newCreativeTabArray.add(this);
    }

    static {
        newCreativeTabArray.add(CreativeTabs.tabBlock);
        newCreativeTabArray.add(CreativeTabs.tabDecorations);
        newCreativeTabArray.add(CreativeTabs.tabRedstone);
        newCreativeTabArray.add(CreativeTabs.tabTransport);
        newCreativeTabArray.add(CreativeTabs.tabMisc);
        newCreativeTabArray.add(CreativeTabs.tabAllSearch);
        newCreativeTabArray.add(CreativeTabs.tabFood);
        newCreativeTabArray.add(CreativeTabs.tabTools);
        newCreativeTabArray.add(CreativeTabs.tabCombat);
        newCreativeTabArray.add(CreativeTabs.tabBrewing);
        newCreativeTabArray.add(CreativeTabs.tabMaterials);
        newCreativeTabArray.add(CreativeTabs.tabInventory);
    }
}
