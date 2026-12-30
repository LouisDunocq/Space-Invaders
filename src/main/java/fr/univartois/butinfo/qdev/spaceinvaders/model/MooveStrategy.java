package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;

public interface MooveStrategy {
    void updateSpeedMoove(VaisseauAlien alien);
}
