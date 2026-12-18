package com.icraze.fullbright.mixins;

import java.util.Optional;

import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// remove 0..1 clamp on double-value options
@Mixin(OptionInstance.UnitDouble.class)
public abstract class UnitDoubleMixin {
    @Inject(method = "validateValue(Ljava/lang/Double;)Ljava/util/Optional;", at = @At("RETURN"), cancellable = true)
    private void fullbright$unlimitValidateValues(Double value, CallbackInfoReturnable<Optional<Double>> cir) {
        cir.setReturnValue(Optional.of(value));
    }
}
