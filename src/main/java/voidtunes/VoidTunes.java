package voidtunes;

import necesse.engine.modLoader.annotations.ModEntry;
import voidtunes.loaders.VoidTunesMusic;

@ModEntry
public class VoidTunes {

    public static VoidTunesSettings SETTINGS;

    public VoidTunesSettings initSettings() {
        SETTINGS = new VoidTunesSettings();
        return SETTINGS;
    }

    public void init() {
        SETTINGS.logLoadedSettings();

        VoidTunesMusic.load();
        VoidTunesMusic.Vinyls.load();
    }

    public void initResources() {

    }

    public void postInit() {

    }

}
