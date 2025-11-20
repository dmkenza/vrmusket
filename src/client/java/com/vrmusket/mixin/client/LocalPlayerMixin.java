package com.vrmusket.mixin.client;

import ewewukek.musketmod.GunItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {

    @Inject(method = "startUsingItem", at = @At("HEAD"), cancellable = true, order = 994)
    private void onStartUsingItem(InteractionHand hand, CallbackInfo ci) {
        LocalPlayer player = (LocalPlayer) (Object) this;

        // Проверяем: нажали ПКМ оффхендом, а в мейне мушкет
        if (hand == InteractionHand.OFF_HAND) {
            ItemStack offhand = player.getOffhandItem();
            ItemStack mainhand = player.getMainHandItem();

            if (offhand.getItem() instanceof ShieldItem || mainhand.getItem() instanceof ShieldItem) {
                // 🔒 Блокируем поднятие щита, если в мейне мушкет
                ci.cancel();
            }
        }
    }
}