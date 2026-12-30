package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;

/**
 * Composite : applique une variante dans la moitié gauche de l'écran
 * et une autre dans la moitié droite.
 */
public class StrategyMooveCompositeScreenHalf implements MooveStrategy {

    private final MooveStrategy gauche;
    private final MooveStrategy droite;
    private final double largeurEcran;

    /**
     * @param gauche       Stratégie utilisée dans la moitié gauche.
     * @param droite       Stratégie utilisée dans la moitié droite.
     * @param largeurEcran Largeur du plateau de jeu.
     */
    public StrategyMooveCompositeScreenHalf(MooveStrategy gauche, MooveStrategy droite,
                                            double largeurEcran) {
        this.gauche = gauche;
        this.droite = droite;
        this.largeurEcran = largeurEcran;
    }

    @Override
    public void updateSpeedMoove(VaisseauAlien alien) {
        if (alien.getX() < largeurEcran / 2) {
            gauche.updateSpeedMoove(alien);
        } else {
            droite.updateSpeedMoove(alien);
        }
    }
}