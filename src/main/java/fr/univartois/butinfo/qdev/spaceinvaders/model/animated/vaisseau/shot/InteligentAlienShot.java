package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;

import java.util.Random;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;

public class InteligentAlienShot implements ISystemShot {
    private static final long DELAY_MIN = 1000;
    private static final long DELAY_MAX = 4000;
    private final Random random = new Random();
    private final SpaceInvadersGame game;
    private long cooldown = random.nextLong(DELAY_MIN, DELAY_MAX);

    public InteligentAlienShot(SpaceInvadersGame game) {
        this.game = game;
    }

    @Override
    public boolean alienShot(IAnimated alien, long delta) {
        if (cooldown > 0) {
            cooldown -= delta;
            return false;
        }
        if (Math.abs(alien.getX() - game.getShip().getX()) < 80) {
            cooldown = random.nextLong(DELAY_MIN, DELAY_MAX);
            return true;
        }
        return false;
    }
}
