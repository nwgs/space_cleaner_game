package io.github.space_cleaner_game.objects;

import static io.github.space_cleaner_game.resources.Settings_game.SCALE;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;

import io.github.space_cleaner_game.resources.Settings_game;

public class Game_Object {

    public float getX(){
        return body.getPosition().x / SCALE;
    }

    public float getY(){
        return body.getPosition().y / SCALE;
    }

    public void setX(int x){
        body.setTransform(x * SCALE, body.getPosition().y, 0);
    }

    public void setY(int y){
        body.setTransform( body.getPosition().x, y * SCALE, 0);
    }

    public int width;
    public int height;
    public Body body;
    private final Texture texture;

    Game_Object(Texture texture, float x, float y, int width, int height, short cBits, World world){
        this.width = width;
        this.height = height;
        this.texture = texture;
        body = createBody(x, y, cBits, world);

    }



    private Body createBody (float x, float y, short category, World world){
      BodyDef def = new BodyDef();

      def.type = BodyDef.BodyType.DynamicBody;
      def.fixedRotation = true;
      def.gravityScale = category == Settings_game.TRASH_BIT ? 1 : 0;

      Body body = world.createBody(def);

        CircleShape circleShape = new CircleShape();
        circleShape.setRadius(Math.max(width, height) * SCALE / 2f);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = circleShape;
        fixtureDef.density = 0.1f;
        fixtureDef.friction = 1f;
        fixtureDef.filter.categoryBits = category;

        fixtureDef.filter.maskBits = category == Settings_game.TRASH_BIT
            ? (short) (Settings_game.SHIP_BIT | Settings_game.BULLET_BIT)
            : Settings_game.TRASH_BIT;

        fixtureDef.isSensor = true;

        Fixture fixture = body.createFixture(fixtureDef);

        fixture.setUserData(this);

        body.setUserData(this);

        circleShape.dispose();

        body.setTransform(x * SCALE, y * SCALE, 0);
        return body;
    }

    public void draw(SpriteBatch batch){
        batch.draw(texture, getX() - (width / 2f), getY() - (height / 2f), width, height);
    }

    public void hit(){

    }

}
