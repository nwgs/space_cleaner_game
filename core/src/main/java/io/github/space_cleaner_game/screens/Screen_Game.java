package io.github.space_cleaner_game.screens;

import static io.github.space_cleaner_game.Game_Logic.GameState.PAUSED;
import static io.github.space_cleaner_game.Game_Logic.GameState.PLAYING;
import static io.github.space_cleaner_game.resources.Settings_game.SHIP_HEIGHT;
import static io.github.space_cleaner_game.resources.Settings_game.SHIP_WIDTH;
import static io.github.space_cleaner_game.resources.Game_Resources.SHIP_IMG_PATH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

import io.github.space_cleaner_game.GUI.ButtonView;
import io.github.space_cleaner_game.GUI.RecordListView;
import io.github.space_cleaner_game.GUI.TextView;
import io.github.space_cleaner_game.Game_Logic.GameState;
import io.github.space_cleaner_game.managers.ContactManager;
import io.github.space_cleaner_game.GUI.Image_View;
import io.github.space_cleaner_game.GUI.LivesView;
import io.github.space_cleaner_game.Game_Logic.Main;
import io.github.space_cleaner_game.Game_Logic.Session;
import io.github.space_cleaner_game.managers.MemoryManager;
import io.github.space_cleaner_game.resources.Settings_game;
import io.github.space_cleaner_game.GUI.Moving_Bg;
import io.github.space_cleaner_game.objects.Game_Object;
import io.github.space_cleaner_game.objects.Obj_Bullet;
import io.github.space_cleaner_game.objects.Obj_Ship;
import io.github.space_cleaner_game.objects.Obj_Trash;
import io.github.space_cleaner_game.resources.Game_Resources;

public class Screen_Game extends ScreenAdapter {

    Main main;
    Obj_Ship objShip;
    private final Texture shipTexture;
    private final Texture trashTexture;
    private final Texture bulletTexture;
    Session session;
    ArrayList<Obj_Trash> trashArray;
    ArrayList<Obj_Bullet> bulletArray;
    Moving_Bg backgroundView;
    Image_View topBlackOutView;
    LivesView livesView;
    TextView scoreTextView;
    ButtonView pauseButton;
    Image_View fullBlackOut;
    ButtonView homeButton;
    ButtonView continueButton;
    TextView pauseText;
    TextView recordsTextView;
    RecordListView recordsListView;
    ButtonView homeButton2;

    public Screen_Game(Main main){
        this.main = main;
        shipTexture = new Texture(SHIP_IMG_PATH);
        trashTexture = new Texture(Game_Resources.TRASH_IMG_PATH);
        bulletTexture = new Texture(Game_Resources.BULLET_IMG_PATH);
        session = new Session();
        main.world.setContactListener(new ContactManager(session));
        backgroundView = new Moving_Bg(Game_Resources.BG_IMG_PATH);
        topBlackOutView = new Image_View(0, 1180, Game_Resources.BLACK_OUT_TOP_IMG_PATH);
        fullBlackOut = new Image_View(0, 0, Game_Resources.BLACK_OUT_FULL_IMG_PATH);
        trashArray = new ArrayList<>();
        bulletArray = new ArrayList<>();
        livesView = new LivesView(350, 1215);
        scoreTextView = new TextView(main.commonWhiteFont, 50, 1215);
        pauseButton = new ButtonView(605, 1200, 46, 54, Game_Resources.PAUSE_IMG_PATH);
        continueButton = new ButtonView(140, 456, 440, 70, main.commonBlackFont, Game_Resources.LARGE_BUTTON_IMAGE, "Resume");
        homeButton = new ButtonView(140, 551, 440, 70, main.commonBlackFont, Game_Resources.LARGE_BUTTON_IMAGE, "Home");
        pauseText = new TextView(main.largerWhiteFont, 260, 960, "PAUSED");

        recordsListView = new RecordListView(main.commonWhiteFont, 690);
        recordsTextView = new TextView(main.largerWhiteFont, 206, 842, "Last records");
        homeButton2 = new ButtonView(
            280, 365,
            160, 70,
            main.commonBlackFont,
            Game_Resources.SHORT_BUTTON_IMAGE,
            "Home"
        );
    }

    @Override
    public void show(){
        restartGame();
    }

    @Override
    public void render(float delta) {
        boolean moveShip = handleInput();
        if (main.getScreen() != this) return;

        if(session.state == PLAYING) {

            if (session.shouldSpawnTrash()) {

                Obj_Trash objTrash = new Obj_Trash(
                    trashTexture,
                    Settings_game.TRASH_WIDTH,
                    Settings_game.TRASH_HEIGHT,
                    main.world,
                    1
                );

                Obj_Trash big_Trash = new Obj_Trash(
                    trashTexture,
                    Settings_game.TRASH_WIDTH * 2,
                    Settings_game.TRASH_HEIGHT * 2,
                    main.world,
                    2);

                Obj_Trash little_Trash = new Obj_Trash(
                    trashTexture,
                    Settings_game.TRASH_WIDTH / 2,
                    Settings_game.TRASH_HEIGHT / 2,
                    main.world,
                    4);

                trashArray.add(objTrash);
                trashArray.add(big_Trash);
                trashArray.add(little_Trash);
            }

            if (objShip.need_To_Shoot()) {
                Obj_Bullet objBullet = new Obj_Bullet(
                    bulletTexture,
                    objShip.getX(),
                    objShip.getY() + objShip.height / 2,
                    Settings_game.BULLET_WIDTH,
                    Settings_game.BULLET_HEIGHT,
                    main.world
                );
                bulletArray.add(objBullet);
                if (main.audioManager.soundON)   main.audioManager.shooting.play();
            }

            main.stepWorld(delta, () -> {
                if (moveShip) objShip.move(main.touch);
            });
            objShip.put_in_frame();
            updateTrash();
            updateBullet();
            backgroundView.move(delta);
            livesView.setLeftLives(objShip.getLivesLeft());

            if (!objShip.isAlive()) {
                session.endGame();
                recordsListView.setRecords(MemoryManager.loadRecordsTable());
            } else {
                session.updateScore();
            }
            scoreTextView.setText("Score: " + session.getScore());
        }
        draw();
    }

    @Override
    public void pause() {
        if (session.state == PLAYING) session.pauseGame();
    }

    private boolean handleInput() {
        if (!Gdx.input.isTouched()) return false;

        main.readTouch();
        boolean pressed = Gdx.input.justTouched();
        switch (session.state) {
            case PLAYING:
                if (pressed && pauseButton.isHit(main.touch.x, main.touch.y)) {
                    session.pauseGame();
                    playButtonSound();
                    return false;
                }
                return main.touch.x >= 0 && main.touch.x <= Settings_game.SCR_WIDTH
                    && main.touch.y >= 0 && main.touch.y < Settings_game.SCR_HEIGHT - 100;
            case PAUSED:
                if (pressed && continueButton.isHit(main.touch.x, main.touch.y)) {
                    session.resumeGame();
                    playButtonSound();
                } else if (pressed && homeButton.isHit(main.touch.x, main.touch.y)) {
                    main.setScreen(main.mainMenu);
                    playButtonSound();
                }
                break;
            case ENDED:
                if (pressed && homeButton2.isHit(main.touch.x, main.touch.y)) {
                    main.setScreen(main.mainMenu);
                }
                break;
        }
        return false;
    }

    private void playButtonSound() {
        if (main.audioManager.soundON) main.audioManager.shooting.play();
    }

    private void draw(){
        main.camera.update();
        main.batch.setProjectionMatrix(main.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        main.batch.begin();
        backgroundView.draw(main.batch);
        for (Obj_Trash trash : trashArray) trash.draw(main.batch);
        for (Obj_Trash big_Trash : trashArray) big_Trash.draw(main.batch);
        for (Obj_Trash little_Trash : trashArray) little_Trash.draw(main.batch);
        objShip.draw(main.batch);
        for (Obj_Bullet bullet : bulletArray) bullet.draw(main.batch);
        topBlackOutView.draw(main.batch);
        scoreTextView.draw(main.batch);
        livesView.draw(main.batch);
        pauseButton.draw(main.batch);
        if(session.state == PAUSED){
            fullBlackOut.draw(main.batch);
            pauseText.draw(main.batch);
            continueButton.draw(main.batch);
            homeButton.draw(main.batch);
        } else if (session.state == GameState.ENDED) {
            fullBlackOut.draw(main.batch);
            recordsTextView.draw(main.batch);
            recordsListView.draw(main.batch);
            homeButton2.draw(main.batch);
        }
        main.batch.end();
    }

    private void updateTrash() {

        trashArray.removeIf(trash -> {
            if (trash.isAlive() && trash.isInFrame()) return false;

            if (!trash.isAlive() && main.audioManager.soundON) {
                main.audioManager.destroying.play(0.2f);
            }
            destroy(trash);
            return true;
        });
    }

    private void updateBullet() {
        bulletArray.removeIf(bullet -> {
            if (!bullet.has_Been_Destroyed()) return false;
            destroy(bullet);
            return true;
        });
    }

    private void destroy(Game_Object object) {
        main.world.destroyBody(object.body);
    }

    @Override
    public void hide() {
        trashArray.forEach(this::destroy);
        trashArray.clear();
        bulletArray.forEach(this::destroy);
        bulletArray.clear();
        if (objShip != null) {
            destroy(objShip);
            objShip = null;
        }
    }

    private void restartGame() {
        objShip = new Obj_Ship(
            Settings_game.SCR_WIDTH / 2, 150, SHIP_WIDTH, SHIP_HEIGHT, shipTexture, main.world
        );
        main.resetWorldStep();
        session.startGame();
        scoreTextView.setText("Score: 0");
        livesView.setLeftLives(objShip.getLivesLeft());
    }

    @Override
    public void dispose() {
        shipTexture.dispose();
        trashTexture.dispose();
        bulletTexture.dispose();
        backgroundView.dispose();
        topBlackOutView.dispose();
        fullBlackOut.dispose();
        livesView.dispose();
        pauseButton.dispose();
        homeButton.dispose();
        homeButton2.dispose();
        continueButton.dispose();
    }
}
