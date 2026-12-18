package com.icraze.fullbright.mixins;

import com.icraze.fullbright.Fullbright;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Options.class)
public abstract class FullbrightMixin {
    @Final
    @Shadow
    private OptionInstance<Double> gamma;

    @Inject(method = "gamma", at = @At("RETURN"))
    private void fullbright$applyGamma(CallbackInfoReturnable<OptionInstance<Double>> cir) {
        if (Fullbright.fullbright()) {
            if (gamma.get() != Fullbright.FULLBRIGHT_GAMMA) {
                gamma.set(Fullbright.FULLBRIGHT_GAMMA);
            }
        } else if (gamma.get() == Fullbright.FULLBRIGHT_GAMMA) {
            gamma.set(Fullbright.DEFAULT_GAMMA);
        }
    }
}
