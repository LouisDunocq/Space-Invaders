package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;

public class PositionCompositeShot implements ISystemShot {

    private final SpaceInvadersGame game;
    private final ISystemShot up;
    private final ISystemShot down;

    public PositionCompositeShot(SpaceInvadersGame game, ISystemShot up, ISystemShot down) {
        this.game = game;
        this.up = up;
        this.down = down;
    }

    @Override
    public boolean alienShot(IAnimated alien, long delta) {
        if (alien.getY() < game.getWidth() / 2) {
            return up.alienShot(alien, delta);
        }
        return down.alienShot(alien, delta);
    }
}