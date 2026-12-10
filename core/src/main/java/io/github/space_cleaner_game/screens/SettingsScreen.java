package io.github.space_cleaner_game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

import io.github.space_cleaner_game.GUI.ButtonView;
import io.github.space_cleaner_game.GUI.Image_View;
import io.github.space_cleaner_game.GUI.Moving_Bg;
import io.github.space_cleaner_game.GUI.TextView;
import io.github.space_cleaner_game.Game_Logic.Main;
import io.github.space_cleaner_game.managers.MemoryManager;
import io.github.space_cleaner_game.resources.Game_Resources;

public class SettingsScreen extends ScreenAdapter {

    Main main;
    Moving_Bg bg;
    ButtonView returnButton;
    TextView title;
    TextView musicText;
    TextView recordsReset;
    TextView soundSettings;
    Image_View blackoutImage;

    public SettingsScreen(Main main){

        this.main = main;

        bg = new Moving_Bg(Game_Resources.BG_IMG_PATH);
        title = new TextView(main.largerWhiteFont, 256, 956, "Settings");
        blackoutImage = new Image_View(85, 365,Game_Resources.BLACKOUT_MIDDLE_IMG_PATH);
        musicText = new TextView(main.commonWhiteFont,  173, 717, "music:" + "ON");
        soundSettings = new TextView(main.commonWhiteFont, 173, 658, "sounds:" + "ON");
        recordsReset = new TextView(main.commonWhiteFont, 173, 599, "reset records");
        returnButton = new ButtonView(280, 447, 160, 70, main.commonBlackFont, Game_Resources.SHORT_BUTTON_IMAGE, "return");

    }

    @Override
    public void show() {
        musicText.setText("music: " + translateStateToText(main.audioManager.musicON));
        soundSettings.setText("sounds: " + translateStateToText(main.audioManager.soundON));
        recordsReset.setText("reset records");
    }

    @Override
    public void render(float delta){
        handleInput();

        main.camera.update();
        main.batch.setProjectionMatrix(main.camera.combined);
        ScreenUtils.clear(Color.CLEAR);


        draw(main.batch);

    }

    void handleInput() {
        if (Gdx.input.justTouched()) {
            main.readTouch();

            if (returnButton.isHit(main.touch.x, main.touch.y)) {
                main.setScreen(main.mainMenu);
                return;
            }
            if (recordsReset.isHit(main.touch.x, main.touch.y)) {
                MemoryManager.saveTableOfRecords(new ArrayList<>());
                recordsReset.setText("reset records (cleared)");
            }
            if (musicText.isHit(main.touch.x, main.touch.y)) {
                MemoryManager.saveMusicSettings(!MemoryManager.loadIsMusicOn());
                main.audioManager.updateMusicFlag();
                musicText.setText("music: " + translateStateToText(main.audioManager.musicON));
            }
            if (soundSettings.isHit(main.touch.x, main.touch.y)) {
                MemoryManager.saveSoundSettings(!main.audioManager.soundON);
                main.audioManager.updateSoundFlag();
                soundSettings.setText("sounds: " + translateStateToText(main.audioManager.soundON));
            }
        }

    }

    private void draw(SpriteBatch batch){

        batch.begin();

        bg.draw(main.batch);
        title.draw(main.batch);
        musicText.draw(main.batch);
        soundSettings.draw(main.batch);
        recordsReset.draw(main.batch);
        returnButton.draw(main.batch);

        batch.end();

    }

    private String translateStateToText(boolean state){

        return state ? "ON" : "OFF";

    }


    @Override
    public void dispose(){
        bg.dispose();
        blackoutImage.dispose();
        returnButton.dispose();
    }

}
