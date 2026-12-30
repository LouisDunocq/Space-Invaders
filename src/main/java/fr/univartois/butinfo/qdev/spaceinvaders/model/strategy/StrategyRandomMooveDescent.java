package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;
import java.util.Random;

/**
 * Stratégie de mouvement aléatoire avec des descentes rapides aleatoires pour les vaisseaux aliens.
 */
public class StrategyRandomMooveDescent implements MooveStrategy {


        private static final double PROBA_PIQUE = 0.005;
        private static final double PROBA_CHANGEMENT = 0.015;
        private final Random rand = new Random();

        private boolean enKamikaze = false;
        private int stepCounter = 0;
        private double savedVerticalSpeed = 0;

        /**
         * Met à jour la vitesse et le mouvement de l'alien à chaque étape du jeu.
         *
         * @param alien Le vaisseau alien concerné par la stratégie.
         */
        @Override
        public void updateSpeedMoove(VaisseauAlien alien) {
            if (alien.toucheLaBordure()) {
                alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
            }

            if (enKamikaze) {
                kamikaze(alien);
            } else if (rand.nextDouble() < PROBA_PIQUE) {
                enKamikaze = true;
                stepCounter = 0;
                savedVerticalSpeed = alien.getVerticalSpeed();
            } else if (alien.toucheLaBordure()) {
                alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
                alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.02);
            } else if (rand.nextDouble() < PROBA_CHANGEMENT) {
                changerDirection(alien);
            }
        }

        /**
         * Gère la séquence du piqué et de la remontée en fonction du nombre de pas écoulés.
         *
         * @param alien Le vaisseau alien effectuant le mouvement.
         */
        private void kamikaze(VaisseauAlien alien) {
            stepCounter++;

            if (alien.toucheLaBordure()) {
                alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
            }

            if (stepCounter <= 20) {
                alien.setVerticalSpeed(200.0);
            } else if (stepCounter <= 40) {
                alien.setVerticalSpeed(-150.0);
            } else {
                alien.setVerticalSpeed(savedVerticalSpeed);
                enKamikaze = false;
                stepCounter = 0;
            }
        }

        /**
         * Modifie aléatoirement les vitesses horizontales et verticales de l'alien.
         *
         * @param alien Le vaisseau alien dont on change la direction.
         */
        private void changerDirection(VaisseauAlien alien) {
            double sens = 1;
            if (rand.nextBoolean()) {
                sens = -1;
            }
            alien.setHorizontalSpeed(sens * (50 + rand.nextDouble() * 100));
            alien.setVerticalSpeed(0.5 + rand.nextDouble() * 1.5);
        }
    }

