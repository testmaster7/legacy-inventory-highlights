package dev.legacy.inventoryhighlights;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;

final class HighlightColors {
    private static final Logger LOG = LoggerFactory.getLogger("Legacy Inventory Highlights");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir()
            .resolve("legacy-inventory-highlights.json");
    private record SavedColors(String axe, String shield) {}

    int axe = 0xBF91FF;
    int shield = 0xFFD25C;

    void load() {
        if (!Files.isRegularFile(FILE)) return;
        try (Reader reader = Files.newBufferedReader(FILE)) {
            SavedColors saved = GSON.fromJson(reader, SavedColors.class);
            if (saved != null) {
                axe = parse(saved.axe(), axe);
                shield = parse(saved.shield(), shield);
            }
        } catch (IOException | JsonParseException error) {
            LOG.warn("Could not read inventory highlight colors", error);
        }
    }

    static String hex(int rgb) {
        return String.format(Locale.ROOT, "#%06X", rgb & 0xFFFFFF);
    }

    private static int parse(String text, int fallback) {
        return text != null && text.matches("#[0-9A-Fa-f]{6}")
                ? Integer.parseInt(text.substring(1), 16) : fallback;
    }

    void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Path temp = Files.createTempFile(FILE.getParent(), "inventory-highlights-", ".tmp");
            try {
                Files.writeString(temp, GSON.toJson(new SavedColors(hex(axe), hex(shield))) + "\n");
                try {
                    Files.move(temp, FILE, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException ignored) {
                    Files.move(temp, FILE, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(temp);
            }
        } catch (IOException error) {
            LOG.warn("Could not save inventory highlight colors", error);
        }
    }
}
