package io.github.space_cleaner_game.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

import io.github.space_cleaner_game.resources.Game_Resources;

public class AudioManager {
    public Music bgMusic;
    public Sound shooting;
    public Sound destroying;
    public boolean musicON;
    public boolean soundON;

    public AudioManager() {
        bgMusic = Gdx.audio.newMusic(Gdx.files.internal(Game_Resources.BG_MUSIC_PATH));
        shooting = Gdx.audio.newSound(Gdx.files.internal(Game_Resources.SHOOT_SOUND_PATH));
        destroying = Gdx.audio.newSound(Gdx.files.internal(Game_Resources.DESTROY_SOUND_PATH));

        bgMusic.setVolume(0.7f);
        bgMusic.setLooping(true);

        updateSoundFlag();
        updateMusicFlag();
    }

    public void dispose() {
        bgMusic.dispose();
        shooting.dispose();
        destroying.dispose();
    }

    public void updateMusicFlag() {
        musicON = MemoryManager.loadIsMusicOn();
        if (musicON) bgMusic.play();
        else bgMusic.stop();
    }

    public void updateSoundFlag(){
        soundON = MemoryManager.loadIsSoundOn();
    }

}
