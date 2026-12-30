package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.level;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.StrategyRandomMooveDescent;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimatedFactory;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.InteligentAlienShot;

public final class Level3Factory extends AbstractAnimatedFactory {

    @Override
    protected MooveStrategy creerStrategieDeplacement() {
        // déplacement aléatoire + piqués kamikazes vers le bas
        return new StrategyRandomMooveDescent();
    }

    @Override
    protected ISystemShot creerStrategieTir() {
        // aucun changement par rapport au niveau 2
        return new InteligentAlienShot(game);
    }
}