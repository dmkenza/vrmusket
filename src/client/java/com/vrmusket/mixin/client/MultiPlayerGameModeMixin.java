package com.vrmusket.mixin.client;


import ewewukek.musketmod.ClientUtilities;
import ewewukek.musketmod.GunItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin {

    @Shadow
    public abstract void releaseUsingItem(Player player);

    @Inject(
            method = "releaseUsingItem",
            at = @At("HEAD")
    )
    private void onReleaseUsingItem(Player player, CallbackInfo ci) {
        ItemStack usedStack = player.getUseItem();
        // блокируем вызов для загруженного мушкета
        if (usedStack.getItem() instanceof GunItem) {
            //Minecraft.getInstance().rightClickDelay = 4;
        }
    }
}