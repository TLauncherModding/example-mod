package com.asbestosstar.examplemod.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.tlauncher.tlauncher.rmo.TLauncher;

@Mixin(value = TLauncher.class, remap = false)
abstract class TLauncherMixin {
    @Inject(method = "main([Ljava/lang/String;)V", at = @At("HEAD"))
    private static void exampleMod$logStartup(String[] args, CallbackInfo info) {
        System.out.println("[TL Loom Example] TLauncher startup mixin applied");
    }
}
