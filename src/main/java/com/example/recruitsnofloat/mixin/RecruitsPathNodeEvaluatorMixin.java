package com.example.recruitsnofloat.mixin;

import com.example.recruitsnofloat.DivingGearCheck;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.PathType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.talhanation.recruits.entities.ai.navigation.RecruitsPathNodeEvaluator", remap = false)
public abstract class RecruitsPathNodeEvaluatorMixin extends NodeEvaluator {

    @Inject(method = "getPathType", at = @At("RETURN"), cancellable = true, require = 0)
    private void onGetPathType(CallbackInfoReturnable<PathType> cir) {
        Mob mob = this.mob;
        if (mob != null && DivingGearCheck.hasDivingBoots(mob)) {
            PathType type = cir.getReturnValue();
            if (type == PathType.WATER || type == PathType.WATER_BORDER) {
                cir.setReturnValue(PathType.WALKABLE);
            }
        }
    }
}
