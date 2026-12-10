package io.github.space_cleaner_game.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.TimeUtils;

import io.github.space_cleaner_game.resources.Settings_game;

public class Obj_Ship extends Game_Object{

    long last_Shoot_Time;
   private int livesLeft;

    public Obj_Ship(int x, int y, int width, int height, Texture texture, World world) {
        super(texture, x, y, width, height, Settings_game.SHIP_BIT , world);
        body.setLinearDamping(5);
        livesLeft = 3;
    }

    public int getLivesLeft(){
         return this.livesLeft;
    }

    public void put_in_frame(){
        if (getY() > (Settings_game.SCR_HEIGHT / 2f - height / 2f)){ // check up
            setY(Settings_game.SCR_HEIGHT / 2 - height / 2);
        }
       if (getY() <= (height / 2f)){ // check down
            setY(height / 2);
        }

        if (getX() <= (-width / 2f)){
            setX(Settings_game.SCR_WIDTH);

        }

        if (getX() > (Settings_game.SCR_WIDTH)){
            setX(0);
        }
    }

    @Override
    public void hit(){
        if (livesLeft > 0) livesLeft--;
    }

    public boolean isAlive(){
        return livesLeft > 0;
    }

    public void move(Vector3 vector3){

        body.applyForceToCenter(
            new Vector2(
                (vector3.x - getX()) * Settings_game.SHIP_FORCE_RATIO,
                (vector3.y - getY()) * Settings_game.SHIP_FORCE_RATIO
            ),
            true
        );
    }

    public boolean need_To_Shoot(){
        if(TimeUtils.millis() - last_Shoot_Time >= Settings_game.SHOOTING_COOL_DOWN) {
            last_Shoot_Time = TimeUtils.millis();
            return true;
        }
        return false;
    }
}
