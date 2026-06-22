package nodo.cpscounter.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import nodo.cpscounter.CpsCounterMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * MouseHandler#onButton (Mojang mapping, 1.21.11) -> GLFW'den gelen ham mouse
 * button callback'ini yakalar. Bu yöntem tick'e bağlı DEĞİLDİR; basış/bırakış
 * GLFW tarafından anında bildirilir. Bu sayede drag click, jitter ve
 * butterfly click gibi tick aralığından (50ms) daha hızlı tıklama
 * teknikleri de kaçırılmadan sayılır.
 *
 * Gerçek imza (MouseHandler.java decompiled kaynağından doğrulandı):
 *   private void onButton(long l, MouseButtonInfo mouseButtonInfo, int i)
 * - i == 1  -> buton basıldı (GLFW_PRESS)
 * - i == 0  -> buton bırakıldı (GLFW_RELEASE)
 * - mouseButtonInfo.button() == 0 -> sol tık
 */
@Mixin(MouseHandler.class)
public class MouseMixin {

    @Inject(method = "onButton", at = @At("HEAD"))
    private void onMouseButton(long windowPointer, MouseButtonInfo mouseButtonInfo, int action, CallbackInfo ci) {
        // Sadece "basıldı" anını sayıyoruz, "bırakıldı" anını saymıyoruz.
        if (action != 1) return;

        // Sol tık = buton kodu 0
        if (mouseButtonInfo.button() != 0) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        CpsCounterMod.LEFT_CLICK_TRACKER.addClick();
    }
}