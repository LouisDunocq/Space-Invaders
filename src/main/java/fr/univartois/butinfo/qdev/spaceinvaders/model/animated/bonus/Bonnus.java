package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.bonus;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.Player;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.Shot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public abstract class Bonnus extends AbstractAnimated {

    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite L'instance de {@link Sprite} représentant l'objet animé.
     */
    protected Bonnus(
            SpaceInvadersGame game,
            double xPosition, double yPosition,
            Sprite sprite) {

        super(game, xPosition, yPosition, sprite);
        setVerticalSpeed(100);
    }

    @Override
    public boolean onStep(long timeDelta) {
        boolean move = super.onStep(timeDelta);
        if (!move) {
            game.removeAnimated(this);
        }
        return move;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // rien à faire ici : quand le bonus touche le joueur, c'est le joueur
        // (Player.onCollisionWith) qui applique le bonus et qui le retire du jeu.
        // Avant, on faisait (Player) other, mais le vaisseau est maintenant
        // enveloppé dans un HealthDecorator, donc le cast plantait.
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
    public boolean isBonnus() {

        return true ;
    }
    @Override
    public boolean isLifeBonus() {
        return false ;
    }

    public abstract void appliquer(Player player);

    public boolean toucheLaBordure() {
        boolean bordGauche = getX() <= 0 && getHorizontalSpeed() < 0;
        boolean bordDroit = getX() + getWidth() >= game.getWidth() && getHorizontalSpeed() > 0;
        return bordGauche || bordDroit;
    }
}
