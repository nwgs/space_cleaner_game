package io.github.space_cleaner_game.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import com.badlogic.gdx.math.MathUtils;

import io.github.space_cleaner_game.resources.Settings_game;

public class Obj_Trash extends Game_Object {

    public static final int paddingHorizontal = 30;

    int trashLive;

    public Obj_Trash(Texture texture,int width, int height, World world, int trashLive) {
        super(texture,
            MathUtils.random(width / 2 + paddingHorizontal, Settings_game.SCR_WIDTH - width / 2 - paddingHorizontal),
            Settings_game.SCR_HEIGHT + height / 2,
            width, height, Settings_game.TRASH_BIT,
                world);
        body.setLinearVelocity(new Vector2(0, -Settings_game.TRASH_VELOCITY));
        this.trashLive = trashLive;
    }

    @Override
    public void hit(){
        trashLive --;
    }

    public boolean isAlive(){
        return trashLive > 0;
    }

    public boolean isInFrame() {
        return getY() + height / 2 > 0;
    }
}
