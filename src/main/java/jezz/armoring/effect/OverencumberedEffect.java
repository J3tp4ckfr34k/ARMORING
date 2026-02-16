package jezz.armoring.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.util.math.Vec3d;

public class OverencumberedEffect extends StatusEffect {
    protected OverencumberedEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {

        if(entity.isSubmergedInWater()) {
            Vec3d initialVec = entity.getVelocity();
            if (initialVec.y >= 0){
                Vec3d swimVec = new Vec3d(initialVec.x, -0.5,initialVec.z);
                entity.setVelocity(swimVec.multiply(0.5D));}
            return true;
        }

        return super.applyUpdateEffect(entity, amplifier);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }
}