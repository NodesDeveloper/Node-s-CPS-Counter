package nodo.cpscounter;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.network.chat.Component;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Component.literal("CPS Counter Ayarları"));

            ConfigEntryBuilder entryBuilder = builder.entryBuilder();
            ConfigCategory general = builder.getOrCreateCategory(Component.literal("Genel"));

            general.addEntry(entryBuilder.startBooleanToggle(Component.literal("CPS Sayacını Göster"), ModConfig.INSTANCE.showCPS)
                    .setDefaultValue(true)
                    .setSaveConsumer(newValue -> ModConfig.INSTANCE.showCPS = newValue)
                    .build());

            general.addEntry(entryBuilder.startBooleanToggle(Component.literal("Chroma (Gökkuşağı) Modu"), ModConfig.INSTANCE.chromaMode)
                    .setDefaultValue(false)
                    .setSaveConsumer(newValue -> ModConfig.INSTANCE.chromaMode = newValue)
                    .build());

            general.addEntry(entryBuilder.startColorField(Component.literal("Yazı Rengi"), ModConfig.INSTANCE.textColor)
                    .setDefaultValue(0xFFFFFF)
                    .setSaveConsumer(newValue -> ModConfig.INSTANCE.textColor = newValue)
                    .build());

            general.addEntry(entryBuilder.startIntSlider(Component.literal("Yatay Konum (X)"), ModConfig.INSTANCE.posX, 0, 1920)
                    .setDefaultValue(20)
                    .setSaveConsumer(newValue -> ModConfig.INSTANCE.posX = newValue)
                    .build());

            general.addEntry(entryBuilder.startIntSlider(Component.literal("Dikey Konum (Y)"), ModConfig.INSTANCE.posY, 0, 1080)
                    .setDefaultValue(20)
                    .setSaveConsumer(newValue -> ModConfig.INSTANCE.posY = newValue)
                    .build());

            builder.setSavingRunnable(ModConfig::save);

            return builder.build();
        };
    }
}