package nodo.cpscounter;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;

public class CPSOverlay {

    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            Minecraft mc = Minecraft.getInstance();

            // 1. F1 ile GUI gizlenmişse gösterme
            if (mc.options.hideGui) return;

            // 2. Eğer oyun dünyasında değilsek (örneğin ana menüdeysek) gösterme
            if (mc.player == null) return;

            // 3. Kullanıcı CPS sayacını kapattıysa gösterme
            if (!ModConfig.INSTANCE.showCPS) return;

            int cps = CpsCounterMod.LEFT_CLICK_TRACKER.getCps();

            int color;
            if (ModConfig.INSTANCE.chromaMode) {
                // Zamana bağlı, kayan bir HSB renk üretiyoruz (gökkuşağı efekti)
                float hue = (System.currentTimeMillis() % 3000L) / 3000f;
                color = java.awt.Color.HSBtoRGB(hue, 1f, 1f);
            } else {
                color = ModConfig.INSTANCE.textColor;
            }

            // ÖNEMLİ: drawString rengi ARGB ister. Hem config'den gelen
            // textColor (örn. 0xFFFFFF) hem de HSBtoRGB çıktısı alpha
            // kanalını 0 bırakır/kullanmaz; bu da metni şeffaf yapıp
            // ekranda "görünmez" hale getirir. Burada alpha'yı her zaman
            // 0xFF (opak) olarak zorluyoruz.
            color = 0xFF000000 | (color & 0x00FFFFFF);

            drawContext.drawString(mc.font, "CPS: " + cps, ModConfig.INSTANCE.posX, ModConfig.INSTANCE.posY, color, true);
        });
    }
}