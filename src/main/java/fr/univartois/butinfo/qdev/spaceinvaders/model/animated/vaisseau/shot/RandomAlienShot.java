package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;

import java.util.Random;

public class RandomAlienShot implements ISystemShot {
    Random random = new Random();

    @Override
    public boolean alienShot(IAnimated alien, long delta) {
        return random.nextInt(300) == 0;
    }
}
