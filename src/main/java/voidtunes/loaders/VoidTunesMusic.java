package voidtunes.loaders;

import necesse.engine.localization.message.LocalMessage;
import necesse.engine.localization.message.StaticMessage;
import necesse.engine.registries.BiomeRegistry;
import necesse.engine.registries.ItemRegistry;
import necesse.engine.registries.MusicRegistry;
import necesse.engine.sound.GameMusic;
import necesse.inventory.item.miscItem.VinylItem;
import voidtunes.biomes.*;

import java.awt.*;

public class VoidTunesMusic {
    public static GameMusic DarkMagma;
    public static GameMusic UnforgivingCold;
    public static GameMusic ShiftingBeneath;
    public static GameMusic FathomlessVines;

    public static void load() {
        // Dark Magma (Forest deep cave incursion)
        DarkMagma = MusicRegistry.registerMusic("darkmagma", "music/darkmagma",
                new StaticMessage("Dark Magma"),
                new Color(0.1f, 0.1f, 0.1f, 1f),
                new Color(0.5f, 0.1f, 0.6f, 1f),
                new LocalMessage("itemtooltip", "fromvoidtunesost"));
        BiomeRegistry.FOREST_DEEP_CAVE_INCURSION = BiomeRegistry.registerBiome("voidtunes_forestdeepcave", new VoidTunesForestIncursionBiome(), false);

        // Unforgiving Cold (Snow deep cave incursion)
        UnforgivingCold = MusicRegistry.registerMusic("unforgivingcold", "music/unforgivingcold",
                new StaticMessage("Unforgiving Cold"),
                new Color(0.1f, 0.1f, 0.1f, 1f),
                new Color(0.5f, 0.1f, 0.6f, 1f),
                new LocalMessage("itemtooltip", "fromvoidtunesost"));
        BiomeRegistry.SNOW_DEEP_CAVE_INCURSION = BiomeRegistry.registerBiome("voidtunes_snowdeepcave", new VoidTunesSnowIncursionBiome(), false);

        // Shifting Beneath (Desert deep cave incursion)
        ShiftingBeneath = MusicRegistry.registerMusic("shiftingbeneath", "music/shiftingbeneath",
                new StaticMessage("Shifting Beneath"),
                new Color(0.1f, 0.1f, 0.1f, 1f),
                new Color(0.5f, 0.1f, 0.6f, 1f),
                new LocalMessage("itemtooltip", "fromvoidtunesost"));
        BiomeRegistry.DESERT_DEEP_CAVE_INCURSION = BiomeRegistry.registerBiome("voidtunes_desertdeepcave", new VoidTunesDesertIncursionBiome(), false);

        // Fathomless Vines (Swamp deep cave incursion)
        FathomlessVines = MusicRegistry.registerMusic("fathomlessvines", "music/fathomlessvines",
                new StaticMessage("Fathomless Vines"),
                new Color(0.1f, 0.1f, 0.1f, 1f),
                new Color(0.5f, 0.1f, 0.6f, 1f),
                new LocalMessage("itemtooltip", "fromvoidtunesost"));
        BiomeRegistry.SWAMP_DEEP_CAVE_INCURSION = BiomeRegistry.registerBiome("voidtunes_swampdeepcave", new VoidTunesSwampIncursionBiome(), false);
    }

    public static class Vinyls {

        public static void load()
        {
            ItemRegistry.registerItem("vinyl_darkmagma", new VinylItem(DarkMagma), 50, true);
            ItemRegistry.registerItem("vinyl_unforgivingcold", new VinylItem(UnforgivingCold), 50, true);
            ItemRegistry.registerItem("vinyl_shiftingbeneath", new VinylItem(ShiftingBeneath), 50, true);
            ItemRegistry.registerItem("vinyl_fathomlessvines", new VinylItem(FathomlessVines), 50, true);
        }
    }
}

