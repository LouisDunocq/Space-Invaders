package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau;

import fr.univartois.butinfo.qdev.spaceinvaders.model.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.NoAlienShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.Shot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.*;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

import java.util.Objects;

public class VaisseauAlien extends AbstractAnimated {


    private MooveStrategy strat = new StrategyMooveLV1();
    private ISystemShot shotAlien = new NoAlienShot();

    public VaisseauAlien(SpaceInvadersGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        setHorizontalSpeed(75);
        setVerticalSpeed(1);

        double choice = Math.random();
        if (choice < 0.20) {
            setStrategy(new StrategyRandomMooveDescent());
        } else if (choice < 0.40) {
            setStrategy(new StrategyMooveWave());
        } else if (choice < 0.60) {
            setStrategy(new StrategyMooveAccelerating());
        } else if (choice < 0.80){
            setStrategy(new StrategyRandomMoove());
        }
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // Par défaut, cette méthode ne fait rien.
    }

    @Override
    public boolean objectCollision(Shot shot) {
        return false;
    }

    @Override
    public boolean alienCollision(VaisseauAlien alien) {
        return true;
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
        return true;
    }

    @Override
    public boolean isLifeBonus() {
        return false ;
    }
    @Override
    public boolean isBonnus() {

        return false;
    }

    public void setShootStrategy(ISystemShot shotAlien) {
        this.shotAlien = shotAlien;
    }

    public void setStrategy(MooveStrategy strat) {
        this.strat = strat;
    }

    @Override
    public boolean onStep(long delta) {
        strat.updateSpeedMoove(this);

        double newX = xPosition.get() + (getHorizontalSpeed() * delta) / 100;
        double newY = yPosition.get() + (getVerticalSpeed() * delta) / 100;
        xPosition.set(newX);
        yPosition.set(newY);

        if (getY() >= game.getBottomLimit()) {
            game.alienReachedPlanet();
        }

        if (shotAlien.alienShot(this, delta * 5)) {
            game.fireAlienShot(this);
        }
        return true;
    }

    public boolean toucheLaBordure() {
        boolean bordGauche = getX() <= 0 && getHorizontalSpeed() < 0;
        boolean bordDroit = getX() + getWidth() >= game.getWidth() && getHorizontalSpeed() > 0;
        return bordGauche || bordDroit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VaisseauAlien alien = (VaisseauAlien) o;
        return xPosition.equals(alien.xPosition) && yPosition.equals(alien.yPosition);
    }
    @Override
    public int hashCode() {
        return Objects.hash(xPosition, yPosition);
    }
}
