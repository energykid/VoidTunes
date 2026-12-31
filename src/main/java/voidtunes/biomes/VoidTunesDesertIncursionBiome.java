package voidtunes.biomes;

import necesse.engine.AbstractMusicList;
import necesse.engine.MusicList;
import necesse.engine.sound.GameMusic;
import necesse.entity.mobs.PlayerMob;
import necesse.level.maps.Level;
import necesse.level.maps.biomes.incursions.DesertDeepCaveBiome;
import voidtunes.loaders.VoidTunesMusic;

public class VoidTunesDesertIncursionBiome extends DesertDeepCaveBiome {
    @Override
    public AbstractMusicList getLevelMusic(Level level, PlayerMob perspective) {
        return new MusicList(new GameMusic[]{VoidTunesMusic.ShiftingBeneath});
    }
}
