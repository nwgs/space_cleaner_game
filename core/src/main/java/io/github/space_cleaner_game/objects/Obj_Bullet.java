package io.github.space_cleaner_game.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import io.github.space_cleaner_game.resources.Settings_game;

public class Obj_Bullet extends Game_Object{
    public Obj_Bullet(Texture texture, float x, float y, int width, int height, World world) {
        super(texture, x, y, width, height, Settings_game.BULLET_BIT, world);
        body.setLinearVelocity(new Vector2(0, Settings_game.BULLET_VELOCITY));
        body.setBullet(true);
        wasHit = false;
    }

    boolean wasHit;


    public boolean has_Been_Destroyed(){
        return wasHit || (getY() > (Settings_game.SCR_HEIGHT + height / 2));
    }

    @Override
    public void hit() {
        wasHit = true;
    }
}
