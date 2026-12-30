package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;

/**
 * Stratégie de mouvement sinusoïdal pour les vaisseaux aliens,
 * créant une ondulation horizontale fluide lors de la descente.
 */
public class StrategyMooveWave implements MooveStrategy {

    private int stepCounter = 0;
    private static final double FREQUENCE = 0.1;
    private static final double AMPLITUDE = 90.0;

    /**
     * Met à jour la vitesse et le mouvement de l'alien à chaque étape du jeu.
     *
     * @param alien Le vaisseau alien concerné par la stratégie.
     */
    @Override
    public void updateSpeedMoove(VaisseauAlien alien) {
        stepCounter++;

        if (alien.toucheLaBordure()) {
            alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
        }

        double vitesseVerticale = Math.sin(stepCounter * FREQUENCE) * AMPLITUDE;
        alien.setVerticalSpeed(vitesseVerticale);
    }
}
