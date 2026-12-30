package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.Shot;

import java.util.Objects;

public class Wall extends AbstractAnimated {
    private IWallState state;
    public Wall(SpaceInvadersGame game, double x, double y, IWallState state) {
        super(game, x, y, state.getSprite());
        this.state= state;

    }

    public void destroy() {
        game.removeAnimated(this);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // Par défaut, cette méthode ne fait rien.
    }

    public void setState(IWallState state) {
        this.state = state;
        setSprite(state.getSprite());
    }

    @Override
    public boolean objectCollision(Shot shot) {
        game.removeAnimated(shot);
        state.onHit(this);
        return false;
    }

    @Override
    public boolean alienCollision(VaisseauAlien alien) {
        destroy();
        return false;
    }

    @Override
    public boolean isShot() {
        return false;
    }

    @Override
    public boolean isPlayer() {
        return false;
    }

    @Override
    public boolean isAlien() {
        return false;
    }

    @Override
    public boolean isLifeBonus() {
        return false ;
    }

    @Override
    public boolean isBonnus() {
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Wall wall = (Wall) o;
        return Objects.equals(state, wall.state);
    }
    @Override
    public int hashCode() {
        return 0;
    }

}
