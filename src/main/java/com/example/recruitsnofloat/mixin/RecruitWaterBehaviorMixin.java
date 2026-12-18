package com.example.recruitsnofloat.mixin;

import com.example.recruitsnofloat.DivingGearCheck;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.pathfinder.PathType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.talhanation.recruits.entities.AbstractRecruitEntity", remap = false)
public class RecruitWaterBehaviorMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTickTail(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        if (self.level().isClientSide) return;

        if (DivingGearCheck.shouldDisableFloat(self)) {
            // บังคับให้ AI มองว่าน้ำไม่มี penalty เหมือนเดินบนบก
            self.setPathfindingMalus(PathType.WATER, 0.0F);
            self.setPathfindingMalus(PathType.WATER_BORDER, 0.0F);
            self.getNavigation().setCanFloat(false);

            // ถ้าอยู่ในน้ำแล้ว ให้ไม่พยายามกระโดด/ลอยขึ้นมาเอง
            if (self.isInWater()) {
                self.setJumping(false);
            }
        }
    }
}
