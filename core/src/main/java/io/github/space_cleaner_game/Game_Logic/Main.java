package io.github.space_cleaner_game.Game_Logic;

import static io.github.space_cleaner_game.resources.Settings_game.POSITION_ITERATIONS;
import static io.github.space_cleaner_game.resources.Settings_game.STEP_TIME;
import static io.github.space_cleaner_game.resources.Settings_game.VELOCITY_ITERATIONS;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.physics.box2d.World;

import io.github.space_cleaner_game.GUI.FontBuilder;
import io.github.space_cleaner_game.managers.AudioManager;
import io.github.space_cleaner_game.resources.Settings_game;
import io.github.space_cleaner_game.screens.MenuScreen;
import io.github.space_cleaner_game.resources.Game_Resources;
import io.github.space_cleaner_game.screens.Screen_Game;
import io.github.space_cleaner_game.screens.SettingsScreen;

public class Main extends Game {
    public BitmapFont commonWhiteFont;
    public BitmapFont largerWhiteFont;
    public BitmapFont commonBlackFont;
    public World world;
    public SpriteBatch batch;
    public OrthographicCamera camera;
    public Screen_Game screen_game;
    public final Vector3 touch = new Vector3();
    private FitViewport viewport;
    private float accumulator;
    public MenuScreen mainMenu;
    public AudioManager audioManager;
    public SettingsScreen settingsScreen;

    @Override
    public void create() {
        Box2D.init();

        world = new World(new Vector2(0, -10), true);
        commonWhiteFont = FontBuilder.generate(24, Color.WHITE, Game_Resources.TEXT_FONT);
        commonBlackFont = FontBuilder.generate(24, Color.BLACK, Game_Resources.TEXT_FONT);
        largerWhiteFont = FontBuilder.generate(48, Color.WHITE, Game_Resources.TEXT_FONT);
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(Settings_game.SCR_WIDTH, Settings_game.SCR_HEIGHT, camera);
        screen_game = new Screen_Game(this);
        mainMenu = new MenuScreen(this);
        settingsScreen = new SettingsScreen(this);

        audioManager = new AudioManager();
        resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        setScreen(mainMenu);

    }


    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
        super.resize(width, height);
    }

    public void readTouch() {
        viewport.unproject(touch.set(Gdx.input.getX(), Gdx.input.getY(), 0));
    }

    @Override
    public void dispose() {
        super.dispose();
        screen_game.dispose();
        mainMenu.dispose();
        settingsScreen.dispose();
        audioManager.dispose();
        commonWhiteFont.dispose();
        commonBlackFont.dispose();
        largerWhiteFont.dispose();
        world.dispose();
        batch.dispose();
    }

    public void resetWorldStep() {
        accumulator = 0;
    }

    public void stepWorld(float delta, Runnable beforeStep){
        accumulator += Math.min(delta, 0.25f);

        while (accumulator >= STEP_TIME){
            accumulator -= STEP_TIME;
            beforeStep.run();
            world.step(STEP_TIME, VELOCITY_ITERATIONS, POSITION_ITERATIONS);
        }
    }
}
