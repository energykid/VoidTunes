package voidtunes.loaders;

import necesse.engine.localization.message.LocalMessage;
import necesse.engine.localization.message.StaticMessage;
import necesse.engine.registries.BiomeRegistry;
import necesse.engine.registries.ItemRegistry;
import necesse.engine.registries.MusicRegistry;
import necesse.engine.sound.GameMusic;
import necesse.entity.mobs.hostile.bosses.CorruptedCryoQueenMob;
import necesse.entity.mobs.hostile.bosses.CorruptedFlyingSpiritsHead;
import necesse.entity.mobs.hostile.bosses.CorruptedPestWardenHead;
import necesse.entity.mobs.hostile.bosses.CorruptedSageAndGritStartMob;
import necesse.entity.mobs.hostile.bosses.grimReaper.CorruptedGrimReaperMob;
import necesse.inventory.item.miscItem.VinylItem;
import necesse.inventory.lootTable.LootItemInterface;
import necesse.inventory.lootTable.LootList;
import necesse.inventory.lootTable.lootItem.ChanceLootItem;
import necesse.inventory.lootTable.lootItem.LootItemMultiplierIgnored;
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

        // Fathomless Vines (Swamp deep cave incursion)
        FathomlessVines = MusicRegistry.registerMusic("fathomlessvines", "music/fathomlessvines",
                new StaticMessage("Fathomless Vines"),
                new Color(0.1f, 0.1f, 0.1f, 1f),
                new Color(0.5f, 0.1f, 0.6f, 1f),
                new LocalMessage("itemtooltip", "fromvoidtunesost"));
        BiomeRegistry.SWAMP_DEEP_CAVE_INCURSION = BiomeRegistry.registerBiome("voidtunes_swampdeepcave", new VoidTunesSwampIncursionBiome(), false);

        // Shifting Beneath (Desert deep cave incursion)
        ShiftingBeneath = MusicRegistry.registerMusic("shiftingbeneath", "music/shiftingbeneath",
                new StaticMessage("Shifting Beneath"),
                new Color(0.1f, 0.1f, 0.1f, 1f),
                new Color(0.5f, 0.1f, 0.6f, 1f),
                new LocalMessage("itemtooltip", "fromvoidtunesost"));
        BiomeRegistry.DESERT_DEEP_CAVE_INCURSION = BiomeRegistry.registerBiome("voidtunes_desertdeepcave", new VoidTunesDesertIncursionBiome(), false);
}

    public static class Vinyls {

        public static void load()
        {
            ItemRegistry.registerItem("vinyl_darkmagma", new VinylItem(DarkMagma), 50, true);
            CorruptedGrimReaperMob.lootTable.items.add(new LootItemMultiplierIgnored(new ChanceLootItem(0.2F, "vinyl_darkmagma")));

            ItemRegistry.registerItem("vinyl_unforgivingcold", new VinylItem(UnforgivingCold), 50, true);
            CorruptedCryoQueenMob.lootTable.items.add(new LootItemMultiplierIgnored(new ChanceLootItem(0.2F, "vinyl_unforgivingcold")));

            ItemRegistry.registerItem("vinyl_fathomlessvines", new VinylItem(FathomlessVines), 50, true);
            CorruptedPestWardenHead.lootTable.items.add(new LootItemMultiplierIgnored(new ChanceLootItem(0.2F, "vinyl_fathomlessvines")));

            ItemRegistry.registerItem("vinyl_shiftingbeneath", new VinylItem(ShiftingBeneath), 50, true);
            CorruptedFlyingSpiritsHead.lootTable.items.add(new LootItemMultiplierIgnored(new ChanceLootItem(0.2F, "vinyl_shiftingbeneath")));
        }
    }
}

