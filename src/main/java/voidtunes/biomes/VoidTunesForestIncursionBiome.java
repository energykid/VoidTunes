package voidtunes.biomes;

import necesse.engine.AbstractMusicList;
import necesse.engine.MusicList;
import necesse.engine.localization.message.GameMessage;
import necesse.engine.localization.message.LocalMessage;
import necesse.engine.sound.GameMusic;
import necesse.entity.mobs.PlayerMob;
import necesse.level.maps.Level;
import necesse.level.maps.biomes.Biome;
import necesse.level.maps.biomes.MobSpawnTable;
import voidtunes.loaders.VoidTunesMusic;

public class VoidTunesForestIncursionBiome extends Biome {

    public static MobSpawnTable critters;
    public static MobSpawnTable mobs;

    public VoidTunesForestIncursionBiome() {
    }

    public GameMessage getNewLocalization() {
        return new LocalMessage("biome", "deepcave", "biome", new LocalMessage("biome", "forest"));
    }

    public MobSpawnTable getCritterSpawnTable(Level level) {
        return critters;
    }

    public MobSpawnTable getMobSpawnTable(Level level) {
        return mobs;
    }

    public AbstractMusicList getLevelMusic(Level level, PlayerMob perspective) {
        return new MusicList(new GameMusic[]{VoidTunesMusic.DarkMagma});
    }

    static {
        critters = (new MobSpawnTable()).include(Biome.defaultCaveCritters);
        mobs = (new MobSpawnTable()).add(50, "skeleton").add(50, "corruptedskeleton").add(20, "skeletonthrower").add(20, "corruptedskeletonthrower").add(25, "deepcavespirit").add(25, "corruptedspirit");
    }
}
