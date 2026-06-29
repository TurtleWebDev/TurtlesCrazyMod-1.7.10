package com.tam.tcm.item;

import com.tam.tcm.TCM;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSword;
import net.minecraftforge.common.util.EnumHelper;

public class ItemReallyLongSword extends ItemSword
{
    private static final Item.ToolMaterial REALLYLONG_MATERIAL = EnumHelper.addToolMaterial(
        "REALLYLONG", // name
        3,            // harvestLevel (same as diamond)
        2000,         // maxUses
        8.0F,         // efficiency (same as diamond)
        100.0F,       // damageVsEntity (= 100 attack damage)
        10            // enchantability
    );

    public ItemReallyLongSword(String name)
    {
        super(REALLYLONG_MATERIAL);
        this.setUnlocalizedName(name);
        this.setTextureName(TCM.MODID + ":" + name);
        this.setCreativeTab(CreativeTabs.tabCombat);
    }
}
