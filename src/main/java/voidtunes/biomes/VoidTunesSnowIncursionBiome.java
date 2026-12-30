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

public class VoidTunesSnowIncursionBiome extends Biome {
    public static MobSpawnTable critters;
    public static MobSpawnTable mobs;

    public VoidTunesSnowIncursionBiome() {
    }

    public GameMessage getNewLocalization() {
        return new LocalMessage("biome", "deepcave", "biome", new LocalMessage("biome", "snow"));
    }

    public MobSpawnTable getCritterSpawnTable(Level level) {
        return critters;
    }

    public MobSpawnTable getMobSpawnTable(Level level) {
        return mobs;
    }

    public AbstractMusicList getLevelMusic(Level level, PlayerMob perspective) {
        return new MusicList(new GameMusic[]{VoidTunesMusic.UnforgivingCold});
    }

    static {
        critters = (new MobSpawnTable()).include(Biome.defaultCaveCritters);
        mobs = (new MobSpawnTable()).add(60, "snowwolf").add(60, "corruptedsnowwolf").add(35, "skeleton").add(35, "corruptedskeleton").add(15, "skeletonthrower").add(15, "corruptedskeletonthrower").add(25, "cryoflake").add(25, "corruptedcryoflake").add(10, "ninja").add(10, "corruptedninja");
    }
}
