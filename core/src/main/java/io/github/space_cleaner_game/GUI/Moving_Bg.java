package io.github.space_cleaner_game.GUI;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.space_cleaner_game.resources.Settings_game;

public class Moving_Bg extends View {
    private static final float SPEED = 120f;
    private final Texture texture;
    private float offset;

    public Moving_Bg(String pathToTexture) {
        super(0, 0);
        texture = new Texture(pathToTexture);
    }

    public void move(float delta) {
        offset = (offset + SPEED * delta) % Settings_game.SCR_HEIGHT;
    }

    @Override
    public void draw(SpriteBatch batch) {
        batch.draw(texture, 0, -offset, Settings_game.SCR_WIDTH, Settings_game.SCR_HEIGHT);
        batch.draw(texture, 0, Settings_game.SCR_HEIGHT - offset,
            Settings_game.SCR_WIDTH, Settings_game.SCR_HEIGHT);
    }

    @Override
    public void dispose() {
        texture.dispose();
    }
}
