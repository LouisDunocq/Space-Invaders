package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class AlienShot extends Shot {

    public AlienShot(SpaceInvadersGame game, double x, double y, Sprite sprite) {
        super(game, x, y, sprite);
        setVerticalSpeed(300);
    }

    @Override
    public boolean onStep(long timeDelta) {
        boolean moved = super.onStep(timeDelta);
        if (!moved) {
            game.removeAnimated(this);
        }
        return moved;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (other.isShot() && !(other instanceof AlienShot)) {
            game.removeAnimated(this);
            game.removeAnimated(other);
        } else if (other.isPlayer()) {
            game.removeAnimated(this);
        } else if (!other.isAlien() && !other.isShot()) {
            other.objectCollision(this);
        }
    }
}