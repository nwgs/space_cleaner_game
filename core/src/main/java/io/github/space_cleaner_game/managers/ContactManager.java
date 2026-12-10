package io.github.space_cleaner_game.managers;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Manifold;

import io.github.space_cleaner_game.Game_Logic.Session;
import io.github.space_cleaner_game.objects.Game_Object;
import io.github.space_cleaner_game.objects.Obj_Bullet;
import io.github.space_cleaner_game.objects.Obj_Ship;
import io.github.space_cleaner_game.objects.Obj_Trash;

public class ContactManager implements ContactListener {
    private final Session session;

    public ContactManager(Session session) {
        this.session = session;
    }

    @Override
    public void beginContact(Contact contact) {
        Game_Object first = (Game_Object) contact.getFixtureA().getUserData();
        Game_Object second = (Game_Object) contact.getFixtureB().getUserData();
        boolean trashFirst = first instanceof Obj_Trash;
        Obj_Trash trash = (Obj_Trash) (trashFirst ? first : second);
        Game_Object other = trashFirst ? second : first;

        if (!trash.isAlive()) return;
        if (other instanceof Obj_Bullet) {
            if (((Obj_Bullet) other).has_Been_Destroyed()) return;
            session.destructionRegistration();
        } else if (other instanceof Obj_Ship && !((Obj_Ship) other).isAlive()) {
            return;
        }
        other.hit();
        trash.hit();
    }

    @Override
    public void endContact(Contact contact) {
    }

    @Override
    public void preSolve(Contact contact, Manifold oldManifold) {
    }

    @Override
    public void postSolve(Contact contact, ContactImpulse impulse) {
    }
}
