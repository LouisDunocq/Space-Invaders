package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;

import java.util.List;
import java.util.Random;

public class RandomCompositeShot implements ISystemShot {
    private static final long PERIOD = 5000;

    private final List<ISystemShot> variants;
    private final Random random = new Random();
    private ISystemShot stategie;
    private long time;

    public RandomCompositeShot(List<ISystemShot> variants) {
        this.variants = variants;
        this.stategie = pick();
    }

    private ISystemShot pick() {
        return variants.get(random.nextInt(variants.size()));
    }

    @Override
    public boolean alienShot(IAnimated alien, long delta) {
        time += delta;
        if (time >= PERIOD) {
            time = 0;
            stategie = pick();
        }
        return stategie.alienShot(alien, delta);
    }
}