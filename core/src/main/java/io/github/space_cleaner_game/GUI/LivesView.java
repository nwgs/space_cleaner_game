package io.github.space_cleaner_game.GUI;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.space_cleaner_game.resources.Game_Resources;

public class LivesView extends View {

    Texture texture;
    int leftLives;
    int livesPadding = 6;

    public LivesView(float x, float y) {
        super(x, y);
        texture = new Texture(Game_Resources.LIVES_IMG_PATH);
        this.width = texture.getWidth();
        this.height = texture.getHeight();
        leftLives = 0;
    }

    public void setLeftLives(int leftLives){
        this.leftLives = leftLives;
    }

     @Override
    public void draw(SpriteBatch batch){
        for (int i = 0; i < leftLives; i++) {
            batch.draw(texture, x + i * (width + livesPadding), y, width, height);
        }
     }

    @Override
    public void dispose() {
        texture.dispose();
    }
}
