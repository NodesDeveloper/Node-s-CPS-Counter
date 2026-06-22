package nodo.cpscounter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "nodocpscounter.json");
    
    public static ModConfig INSTANCE = new ModConfig();

    // Ayarlarımız ve varsayılan değerleri
    public boolean showCPS = true;
    public int textColor = 0xFFFFFF; // Beyaz
    public boolean chromaMode = false;
    public int posX = 20;
    public int posY = 20;

    // Ayarları dosyadan yükle
    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                INSTANCE = GSON.fromJson(reader, ModConfig.class);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            save(); // Dosya yoksa varsayılanlarla oluştur
        }
    }

    // Ayarları dosyaya kaydet
    public static void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(INSTANCE, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}