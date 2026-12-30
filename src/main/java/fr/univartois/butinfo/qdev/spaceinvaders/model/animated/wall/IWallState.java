package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public interface IWallState {
    Sprite getSprite();
    void onHit(Wall wall);
}
