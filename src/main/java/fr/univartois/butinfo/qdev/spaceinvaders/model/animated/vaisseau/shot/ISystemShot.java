package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;


import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;

public interface ISystemShot {
    boolean alienShot(IAnimated alien, long delta);
}
