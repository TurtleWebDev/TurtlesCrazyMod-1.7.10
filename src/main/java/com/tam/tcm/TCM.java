package com.tam.tcm;

import com.tam.tcm.item.ItemReallyLongSword;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

@Mod(modid = TCM.MODID, version = TCM.VERSION, name = TCM.NAME)
public class TCM
{
    public static final String MODID = "tcm";
    public static final String NAME = "Turtle's Crazy Mod";
    public static final String VERSION = "@VERSION@";

    public static Item reallyLongSword;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        reallyLongSword = new ItemReallyLongSword("reallyLongSword");
        GameRegistry.registerItem(reallyLongSword, "reallyLongSword");
    }

    @EventHandler
    public void init(FMLInitializationEvent event)
    {
        // Diagonal crafting recipe:
        //   D . .
        //   . D .
        //   . . S
        GameRegistry.addRecipe(new ItemStack(reallyLongSword),
            "D  ",
            " D ",
            "  S",
            'D', Items.diamond,
            'S', Items.stick);
    }
}
