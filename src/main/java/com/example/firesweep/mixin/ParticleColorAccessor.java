package com.example.firesweep.mixin;

import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Particle.class)
public interface ParticleColorAccessor {
    @Invoker("setColor")
    void firesweep$setColor(float red, float green, float blue);
}
