package io.github.space_cleaner_game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.space_cleaner_game.GUI.ButtonView;
import io.github.space_cleaner_game.GUI.Moving_Bg;
import io.github.space_cleaner_game.GUI.TextView;
import io.github.space_cleaner_game.Game_Logic.Main;
import io.github.space_cleaner_game.resources.Game_Resources;

public class MenuScreen extends ScreenAdapter {

    Main main;
    Moving_Bg movingBg;
    TextView title;
    ButtonView startButton;
    ButtonView settingsButton;
    ButtonView exitButton;

    public MenuScreen(Main main){
        this.main = main;
        startButton = new ButtonView(140, 646, 440, 70, main.commonBlackFont, Game_Resources.LARGE_BUTTON_IMAGE, "Start");
        settingsButton = new ButtonView(140, 551, 440, 70, main.commonBlackFont, Game_Resources.LARGE_BUTTON_IMAGE, "Settings");
        exitButton = new ButtonView(140, 456, 440, 70, main.commonBlackFont, Game_Resources.LARGE_BUTTON_IMAGE, "Exit");
        movingBg = new Moving_Bg(Game_Resources.BG_IMG_PATH);
        title = new TextView(main.largerWhiteFont, 180, 960, "Space Cleaner");
    }

    @Override
    public void render(float delta){
        handleInput();
        main.camera.update();
        main.batch.setProjectionMatrix(main.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        main.batch.begin();

        movingBg.draw(main.batch);
        title.draw(main.batch);
        startButton.draw(main.batch);
        settingsButton.draw(main.batch);
        exitButton.draw(main.batch);

        main.batch.end();
    }

    @Override
    public void dispose() {
        movingBg.dispose();
        startButton.dispose();
        settingsButton.dispose();
        exitButton.dispose();
    }

    private void handleInput(){
        if (Gdx.input.justTouched()) {
            main.readTouch();

            if (startButton.isHit(main.touch.x, main.touch.y)) {
                main.setScreen(main.screen_game);
            }
            if (exitButton.isHit(main.touch.x, main.touch.y)) {
                Gdx.app.exit();
            }
            if (settingsButton.isHit(main.touch.x, main.touch.y)) {
                main.setScreen(main.settingsScreen);
            }
        }
    }
}

