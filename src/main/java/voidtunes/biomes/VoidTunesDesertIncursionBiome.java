package voidtunes.biomes;

import necesse.engine.AbstractMusicList;
import necesse.engine.MusicList;
import necesse.engine.localization.message.GameMessage;
import necesse.engine.localization.message.LocalMessage;
import necesse.engine.registries.MusicRegistry;
import necesse.engine.sound.GameMusic;
import necesse.entity.mobs.Mob;
import necesse.entity.mobs.PlayerMob;
import necesse.level.maps.Level;
import necesse.level.maps.biomes.Biome;
import necesse.level.maps.biomes.MobSpawnTable;
import voidtunes.loaders.VoidTunesMusic;

public class VoidTunesDesertIncursionBiome extends Biome {
    public static MobSpawnTable critters;
    public static MobSpawnTable mobs;

    public VoidTunesDesertIncursionBiome() {
    }

    public GameMessage getNewLocalization() {
        return new LocalMessage("biome", "deepcave", "biome", new LocalMessage("biome", "desert"));
    }

    public MobSpawnTable getCritterSpawnTable(Level level) {
        return critters;
    }

    public MobSpawnTable getMobSpawnTable(Level level) {
        return mobs;
    }

    public AbstractMusicList getLevelMusic(Level level, PlayerMob perspective) {
        return new MusicList(new GameMusic[]{VoidTunesMusic.ShiftingBeneath});
    }

    static {
        critters = (new MobSpawnTable()).include(Biome.defaultCaveCritters);
        mobs = (new MobSpawnTable()).add(50, "ancientskeleton").add(50, "corruptedancientskeleton").add(15, "ancientskeletonthrower").add(15, "corruptedancientskeletonthrower").add(25, "desertcrawler").add(25, "corrupteddesertcrawler").addLimited(3, "sandworm", 1, Mob.MOB_SPAWN_AREA.maxSpawnDistance * 2).addLimited(3, "corruptedsandworm", 1, Mob.MOB_SPAWN_AREA.maxSpawnDistance * 2);
    }
}
