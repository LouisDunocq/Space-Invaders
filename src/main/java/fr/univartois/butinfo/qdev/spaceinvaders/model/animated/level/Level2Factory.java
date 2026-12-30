package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.level;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.StrategyMooveAccelerating;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimatedFactory;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.InteligentAlienShot;

public final class Level2Factory extends AbstractAnimatedFactory {

    @Override
    protected MooveStrategy creerStrategieDeplacement() {
        // changement de direction au hasard + accéleration
        return new StrategyMooveAccelerating();
    }

    @Override
    protected ISystemShot creerStrategieTir() {
        // tirent si le joueur est à peu près en dessous d'eux
        // "game" vient de AbstractAnimatedFactory, il sert à connaître la position du vaisseau
        return new InteligentAlienShot(game);
    }
}