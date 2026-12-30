package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall;

import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class DamagedWallState implements IWallState {

    private final Sprite sprite;
    private final IWallState next;

    public DamagedWallState(Sprite sprite, IWallState next) {
        this.sprite = sprite;
        this.next = next;
    }

    @Override
    public Sprite getSprite() {
        return sprite;
    }

    @Override
    public void onHit(Wall wall) {
        wall.setState(next);
    }
}