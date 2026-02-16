package jezz.armoring.effect;

import jezz.armoring.Armoring;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModEffects {
    public static final RegistryEntry<StatusEffect> WEIGHTED = registerStatusEffect("weighted",
            new WeightedEffect(StatusEffectCategory.HARMFUL, 0)
                    .addAttributeModifier(EntityAttributes.GENERIC_MOVEMENT_SPEED,
                            Identifier.of(Armoring.MOD_ID, "weighted"),-0.25f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final RegistryEntry<StatusEffect> OVERENCUMBERED = registerStatusEffect("overencumbered",
            new WeightedEffect(StatusEffectCategory.HARMFUL, 0)
                    .addAttributeModifier(EntityAttributes.GENERIC_MOVEMENT_SPEED,
                            Identifier.of(Armoring.MOD_ID, "overencumbered"),-0.40f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, Identifier.of(Armoring.MOD_ID, "weighted"),
                            8,EntityAttributeModifier.Operation.ADD_VALUE));


    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(Armoring.MOD_ID, name), statusEffect);
    }

    public static void registerEffects(){
        Armoring.LOGGER.info("Registering Mod Effects for " + Armoring.MOD_ID);
    }
}
