package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;

public class NoAlienShot implements ISystemShot {
    @Override
    public boolean alienShot(IAnimated alien, long delta) {
        return false;
    }
}
