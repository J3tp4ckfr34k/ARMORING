package jezz.armoring;

import jezz.armoring.effect.ModEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;

public class ArmorPowerEffects {

    public static void handleEffects(ServerPlayerEntity player, int power) {

        if (power >= 20){
            player.addStatusEffect(
                    new StatusEffectInstance(
                            ModEffects.OVERENCUMBERED, 40, 0, true, false));
        }

        else if (power >= 10) {
            player.addStatusEffect(
                    new StatusEffectInstance(
                            ModEffects.WEIGHTED, 40, 0, true, false));}}}