package awa.Aether_254.damage_indicator.mixin.client;

import awa.Aether_254.damage_indicator.client.DamageIndicatorClient;
import net.minecraft.client.Minecraft;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "handleDamageEvent", at = @At("HEAD"))
    private void damageIndicator$onDamage(DamageSource source, CallbackInfo ci) {
        if ((Object) this == Minecraft.getInstance().player)
            DamageIndicatorClient.show(source);
    }
}
