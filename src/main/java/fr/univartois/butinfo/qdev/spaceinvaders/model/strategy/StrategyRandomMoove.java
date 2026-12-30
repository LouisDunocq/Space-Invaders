package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;
import java.util.Random;

public class StrategyRandomMoove implements MooveStrategy {
    private static final double PROBA_CHANGEMENT = 0.02;
    private final Random rand = new Random();

    @Override
    public void updateSpeedMoove(VaisseauAlien alien) {
        if (alien.toucheLaBordure()) {
            alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
            alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.02);
        } else if (rand.nextDouble() < PROBA_CHANGEMENT) {
            changerDirection(alien);
        }
    }

    private void changerDirection(VaisseauAlien alien) {
        double sens = 1;
        if (rand.nextBoolean()) {
            sens = -1;
        }
        alien.setHorizontalSpeed(sens * (50 + rand.nextDouble() * 100));
        alien.setVerticalSpeed(0.5 + rand.nextDouble() * 1.5);
    }
}

