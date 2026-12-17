package com.example.firesweep.mixin;

import com.example.firesweep.client.SweepPalette;
import net.minecraft.client.particle.AttackSweepParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AttackSweepParticle.class)
public abstract class SweepAttackParticleMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void firesweep$setSelectedColor(CallbackInfo ci) {
        SweepPalette.Tint tint = SweepPalette.current();
        ((ParticleColorAccessor) this).firesweep$setColor(tint.red(), tint.green(), tint.blue());
    }
}
