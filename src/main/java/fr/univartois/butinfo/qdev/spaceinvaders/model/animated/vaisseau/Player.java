package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau;

import fr.univartois.butinfo.qdev.spaceinvaders.model.etat.EtatJoueur;
import fr.univartois.butinfo.qdev.spaceinvaders.model.etat.EtatVulnerable;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.bonus.Bonnus;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.Shot;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class Player extends AbstractAnimated implements EtatJoueur {

    private EtatJoueur etat;
    private HealthDecorator healthDecorator;

    public HealthDecorator getHealthDecorator() {
        return healthDecorator;
    }

    public void setHealthDecorator(HealthDecorator healthDecorator) {
        this.healthDecorator = healthDecorator;
    }

    public void gagnerVie() {
        if (healthDecorator != null) {
            healthDecorator.heal();
        }
    }


    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */
    public Player(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        this.etat = new EtatVulnerable(this);
    }

    // Permet aux états de changer l'état courant du vaisseau
    public void setEtat(EtatJoueur nouvelEtat) {
        this.etat = nouvelEtat;
    }


    // Le vaisseau ne décide plus lui-même : il délègue à son état
    public void recevoirTir() {
        etat.recevoirTir();
    }

    // À appeler depuis le onStep() du vaisseau
    public void onStep() {
        etat.onStep();
    }

    // On fait avancer l'état du joueur à chaque pas, puis on déplace le vaisseau comme avant.
    @Override
    public boolean onStep(long delta) {
        onStep();
        return super.onStep(delta);
    }

    public EtatJoueur getEtat() {
        return etat;
    }

    public void perdreVie() {
        if (healthDecorator != null) {
            healthDecorator.damage();
        } else {
            game.reducePlayerLife();
        }
    }

    // Permet aux états de changer l'apparence du vaisseau (1 = opaque, plus petit = translucide).
    public void setOpacity(double valeur) {
        opacity.set(valeur);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (this.isPlayer() && other.isAlien()) {
            game.playerIsDead();
        } else if (other.isBonnus()) {
            // Si le bonus est géré par le joueur, ou si on délègue à l'objet bonus
            ((Bonnus) other).appliquer(this);
            game.removeAnimated(other);
        }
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

        return true;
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
    public boolean equals(Object obj) {

        return super.equals(obj);
    }
    @Override
    public int hashCode() {
        return super.hashCode();
    }

}
