package com.example.recruitsnofloat.mixin;

import com.example.recruitsnofloat.DivingGearCheck;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FloatGoal.class)
public class VanillaFloatGoalMixin {

    @Inject(method = "canUse", at = @At("HEAD"), cancellable = true)
    private void onCanUse(CallbackInfoReturnable<Boolean> cir) {
        Mob mob = DivingGearCheck.findFieldOfType(this, Mob.class);
        if (mob != null && DivingGearCheck.hasDivingBoots(mob)) {
            cir.setReturnValue(false);
        }
    }
}
