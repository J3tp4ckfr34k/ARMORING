package jezz.armoring;

import jezz.armoring.effect.ModEffects;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.effect.StatusEffect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Armoring implements ModInitializer {
	public static final String MOD_ID = "armoring";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		ModEffects.registerEffects();

		ServerTickEvents.END_SERVER_TICK.register(minecraftServer ->
				minecraftServer.getPlayerManager().getPlayerList().forEach(serverPlayerEntity -> {
					int armorPower = ArmorPowerCalculator.calculate(serverPlayerEntity);
					ArmorPowerEffects.handleEffects(serverPlayerEntity,armorPower);
				}));


		LOGGER.info("Hello Fabric world!");
	}
}