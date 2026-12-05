package com.art5019.art5019s_injustice.helper;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ItemHelper {
    public static void attemptToDamageItem(ItemStack itemStack, int damage) {
        if(itemStack.isDamageableItem()) {
            itemStack.setDamageValue(itemStack.getDamageValue() + damage);
        }
    }
}
