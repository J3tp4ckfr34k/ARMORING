package jezz.armoring.component;

import com.mojang.serialization.Codec;
import jezz.armoring.Armoring;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.UnaryOperator;

public class ModDataComponentTypes {
    public static final ComponentType<Integer> Encumberance =
            register("encumberance", builder-> builder.codec(Codec.INT));


    private static <T>ComponentType<T> register(String name, UnaryOperator<ComponentType.Builder<T>> builderOperator){
        return Registry.register(Registries.DATA_COMPONENT_TYPE, Identifier.of(Armoring.MOD_ID, name),
                builderOperator.apply(ComponentType.builder()).build());
    }

    public static void registerDataComponentTypes(){
        Armoring.LOGGER.info("Registering Data Component Types for " + Armoring.MOD_ID);
    }
}
