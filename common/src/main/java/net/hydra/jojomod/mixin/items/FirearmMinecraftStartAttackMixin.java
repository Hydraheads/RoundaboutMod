package net.hydra.jojomod.mixin.items;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hydra.jojomod.client.KeyInputRegistry;
import net.hydra.jojomod.item.FirearmItem;
import net.hydra.jojomod.item.SteelBallItem;
import net.hydra.jojomod.item.TommyGunItem;
import net.hydra.jojomod.util.C2SPacketUtil;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(Minecraft.class)
public abstract class FirearmMinecraftStartAttackMixin {

    @Shadow
    @Final
    public Options options;

    @Shadow
    protected abstract boolean startAttack();

    @Shadow
    @Nullable
    public LocalPlayer player;

    public boolean rdbt$firearmHoldingDownKey = false;

    @Unique
    private boolean rdbt$steelBallUseWasDown = false;

    @Unique
    private boolean rdbt$steelBallJustToggledOff = false;

    @Unique
    private boolean rdbt$wasUsingSteelBallAtHead = false;

    @Inject(method = "handleKeybinds()V", at = @At("HEAD"))
    private void ifStatementForStartItemForFirearms(CallbackInfo ci) {
        this.rdbt$wasUsingSteelBallAtHead = this.player != null
                && this.player.getUseItem().getItem() instanceof SteelBallItem;

        if (player != null) {
            ItemStack itemStack = player.getMainHandItem();
            ItemStack itemStack2 = player.getOffhandItem();

            if ((this.player.isUsingItem() && (itemStack.getItem() instanceof FirearmItem || itemStack.getItem() instanceof SteelBallItem))
                    || (this.player.isUsingItem() && (itemStack2.getItem() instanceof FirearmItem || itemStack2.getItem() instanceof SteelBallItem))) {
                while(this.options.keyAttack.consumeClick()) {
                    this.startAttack();
                    return;
                }
                if (KeyInputRegistry.fire_firearms.isDown() && !rdbt$firearmHoldingDownKey) {
                    rdbt$firearmHoldingDownKey = true;
                    this.startAttack();
                    return;
                } else if (!KeyInputRegistry.fire_firearms.isDown() && rdbt$firearmHoldingDownKey) {
                    rdbt$firearmHoldingDownKey = false;
                }
            }

            if ((itemStack.getItem() instanceof FirearmItem) || (itemStack2.getItem() instanceof FirearmItem) && (!player.getCooldowns().isOnCooldown(itemStack.getItem()))) {
                if (options.keyAttack.isDown() || KeyInputRegistry.fire_firearms.isDown()) {
                    if (!(player.getUseItem().getItem() instanceof TommyGunItem)) return;
                    C2SPacketUtil.gunShot();
                    return;
                }
            }
        }
    }

    @WrapOperation(
            method = "handleKeybinds",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;isDown()Z")
    )
    private boolean roundabout$toggleSteelBallUse(KeyMapping instance, Operation<Boolean> original) {
        boolean isDown = original.call(instance);
        if (instance == this.options.keyUse && this.player != null) {
            if (this.rdbt$steelBallJustToggledOff) {
                if (isDown) {
                    while (this.options.keyUse.consumeClick()) {
                    }
                    return false;
                }
                this.rdbt$steelBallJustToggledOff = false;
            }

            if (this.rdbt$wasUsingSteelBallAtHead && this.player.getUseItem().getItem() instanceof SteelBallItem) {
                if (isDown && !this.rdbt$steelBallUseWasDown) {
                    this.rdbt$steelBallJustToggledOff = true;
                    while (this.options.keyUse.consumeClick()) {
                    }
                    return false;
                }
                return true;
            }
        }
        return isDown;
    }

    @Inject(method = "handleKeybinds()V", at = @At("RETURN"))
    private void roundabout$recordSteelBallUseKeyState(CallbackInfo ci) {
        this.rdbt$steelBallUseWasDown = this.options.keyUse.isDown();
    }
}