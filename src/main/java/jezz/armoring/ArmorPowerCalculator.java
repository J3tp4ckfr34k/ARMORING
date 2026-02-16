package jezz.armoring;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class ArmorPowerCalculator {

    public static int calculate(PlayerEntity player){
        int value = 0;

        for (ItemStack stack : player.getArmorItems()) {
            if (stack.isEmpty()) continue;
            //NETHERITE
            if(stack.isOf(Items.NETHERITE_HELMET))
                value += 5;
            if(stack.isOf(Items.NETHERITE_CHESTPLATE))
                value += 8;
            if(stack.isOf(Items.NETHERITE_LEGGINGS))
                value += 8;
            if(stack.isOf(Items.NETHERITE_BOOTS))
                value += 6;

            //DIAMOND
            if(stack.isOf(Items.DIAMOND_HELMET))
                value += 5;
            if(stack.isOf(Items.DIAMOND_CHESTPLATE))
                value += 8;
            if(stack.isOf(Items.DIAMOND_LEGGINGS))
                value += 8;
            if(stack.isOf(Items.DIAMOND_BOOTS))
                value += 6;

            //IRON
            if(stack.isOf(Items.IRON_HELMET))
                value += 4;
            if(stack.isOf(Items.IRON_CHESTPLATE))
                value += 6;
            if(stack.isOf(Items.IRON_LEGGINGS))
                value += 5;
            if(stack.isOf(Items.IRON_BOOTS))
                value += 4;

            //GOLD
            if(stack.isOf(Items.GOLDEN_HELMET))
                value += 2;
            if(stack.isOf(Items.GOLDEN_CHESTPLATE))
                value += 5;
            if(stack.isOf(Items.GOLDEN_LEGGINGS))
                value += 3;
            if(stack.isOf(Items.GOLDEN_BOOTS))
                value += 1;

            //CHAIN
            if(stack.isOf(Items.CHAINMAIL_HELMET))
                value += 2;
            if(stack.isOf(Items.CHAINMAIL_CHESTPLATE))
                value += 5;
            if(stack.isOf(Items.CHAINMAIL_LEGGINGS))
                value += 4;
            if(stack.isOf(Items.CHAINMAIL_BOOTS))
                value += 2;
        }

        return value;
    }
}
