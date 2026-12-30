package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall;

import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class CrumblingWallState implements IWallState {

    private final Sprite sprite;

    public CrumblingWallState(Sprite sprite) {
        this.sprite = sprite;
    }

    @Override
    public Sprite getSprite() {
        return sprite;
    }

    @Override
    public void onHit(Wall wall) {
        wall.destroy();
    }
}