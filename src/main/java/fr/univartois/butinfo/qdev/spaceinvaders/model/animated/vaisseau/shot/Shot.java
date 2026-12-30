package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import java.util.Objects;

public class Shot extends AbstractAnimated implements IAnimated {
    int speed=-300;
    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite L'instance de {@link Sprite} représentant l'objet animé.
     */
    public Shot(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        setVerticalSpeed(-300);
    }

    @Override
    public void onCreation() {
        // Par défaut, cette méthode ne fait rien.

    }

    @Override
    public void onSpawn() {
        // Par défaut, cette méthode ne fait rien.

    }

    @Override
    public boolean onStep(long timeDelta) {
        boolean move = super.onStep(timeDelta);
        if (getY()<=game.getTopLimit()){
            game.removeAnimated(this);
        }
        return move;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (this.isShot() && other.isShot()){
            game.removeAnimated(this);
            game.removeAnimated(other);
        }
        else if (this.isShot() && other.isAlien()){
            if (other.objectCollision(this)) {
                game.removeAnimated(this);
            }
        }
        else {
            other.objectCollision(this);
        }
    }

    @Override
    public void onDespawn() {
        // Par défaut, cette méthode ne fait rien.
    }

    public boolean isShot(){
        return true ;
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
    public boolean isBonnus() {

        return false;
    }

    @Override
    public boolean isLifeBonus() {
        return false ;
    }

    @Override
    public boolean objectCollision(Shot shot) {

        return false;
    }

    @Override
    public boolean alienCollision(VaisseauAlien alien) {

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(speed);
    }
@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shot shot = (Shot) o;
        return speed == shot.speed;
}


}
