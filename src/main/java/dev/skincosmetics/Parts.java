package dev.skincosmetics;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Cosmetic shapes, read from parts.json. Units are skin pixels, y up, feet at 0, +z is the front. */
public final class Parts {
    /** color is "main", "dark" or "#RRGGBB"; side is -1 or 1 for wings, else 0 */
    public record Box(float x0, float y0, float z0, float x1, float y1, float z1, String color, int side) {}
    public record Part(boolean head, List<Box> boxes) {}

    private static final Map<String, Part> PARTS = new HashMap<>();

    public static Part get(String name) { return PARTS.get(name); }

    public static void load() {
        try (Reader reader = new InputStreamReader(
                Parts.class.getResourceAsStream("/assets/skincosmetics/parts.json"), StandardCharsets.UTF_8)) {
            for (Map.Entry<String, JsonElement> entry : JsonParser.parseReader(reader).getAsJsonObject().entrySet()) {
                JsonObject part = entry.getValue().getAsJsonObject();
                List<Box> boxes = new ArrayList<>();
                for (JsonElement element : part.getAsJsonArray("boxes")) {
                    JsonArray b = element.getAsJsonArray();
                    boxes.add(new Box(b.get(0).getAsFloat(), b.get(1).getAsFloat(), b.get(2).getAsFloat(),
                            b.get(3).getAsFloat(), b.get(4).getAsFloat(), b.get(5).getAsFloat(),
                            b.get(6).getAsString(), b.get(7).getAsInt()));
                }
                PARTS.put(entry.getKey(), new Part(part.get("anchor").getAsString().equals("head"), boxes));
            }
        } catch (Exception e) {
            throw new IllegalStateException("Could not load cosmetic shapes", e);
        }
    }
}
