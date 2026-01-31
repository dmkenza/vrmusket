package com.vrmusket;

import com.google.gson.JsonObject;

public class VRMusketTags {

    private static final boolean FABRIC;

    static {
        boolean fabricLoader = true;
        try {
            // FIX: Updated class path to NeoForge 1.21+ package structure
            Class.forName("net.neoforged.fml.loading.FMLLoader");
            fabricLoader = false;
        } catch (ClassNotFoundException ignored) {
            // Fallback for older forge versions or actual Fabric
            try {
                Class.forName("net.minecraftforge.fml.loading.FMLLoader");
                fabricLoader = false;
            } catch (ClassNotFoundException ignored2) {}
        }
        FABRIC = fabricLoader;
    }

    // ======== Fabric ========
    private static JsonObject fabricTool(String tag) {
        JsonObject json = new JsonObject();
        json.addProperty("type", "gtceu:tool");
        json.addProperty("tag", tag);
        return json;
    }

    // ======== Forge ========
    private static JsonObject forgeTool(String tag) {
        JsonObject json = new JsonObject();
        json.addProperty("tag", tag);
        return json;
    }

    // ======== Public API ========
    public static JsonObject hammer() {
        return FABRIC ? fabricTool("c:hammers") : forgeTool("c:tools/hammer");
    }

    public static JsonObject file() {
        return FABRIC ? fabricTool("c:files") : forgeTool("c:tools/file");
    }

    public static JsonObject saw() {
        return FABRIC ? fabricTool("c:saws") : forgeTool("c:tools/saw");
    }

    public static JsonObject screwdriver() {
        return FABRIC ? fabricTool("c:screwdrivers") : forgeTool("c:tools/screwdriver");
    }

    public static JsonObject knife() {
        // FIX: Corrected typo "knive" to "knives" and used standard pluralization
        return FABRIC ? fabricTool("c:knives") : forgeTool("c:tools/knife");
    }
}