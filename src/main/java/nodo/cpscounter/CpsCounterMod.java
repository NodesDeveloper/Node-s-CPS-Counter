package nodo.cpscounter;

import net.fabricmc.api.ClientModInitializer;

public class CpsCounterMod implements ClientModInitializer {
    public static final ClickTracker LEFT_CLICK_TRACKER = new ClickTracker();

    @Override
    public void onInitializeClient() {
        // Config yükleme
        ModConfig.load();

        // HUD ekranını kayıt etme
        CPSOverlay.register();

        // Tıklama sayımı artık MouseMixin (mixin.MouseMixin) tarafından
        // GLFW mouse button event'i üzerinden yakalanıyor. Tick bazlı
        // (END_CLIENT_TICK) yöntem kaldırıldı çünkü saniyede 20 tick
        // sınırı, drag click / jitter / butterfly gibi tick aralığından
        // (50ms) daha hızlı basış-bırakışları kaçırıyordu.
    }
}