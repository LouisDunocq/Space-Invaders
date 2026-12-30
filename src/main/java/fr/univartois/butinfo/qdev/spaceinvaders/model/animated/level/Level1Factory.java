package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.level;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.StrategyMooveLV1;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AbstractAnimatedFactory;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.NoAlienShot;

public final class Level1Factory extends AbstractAnimatedFactory {

    @Override
    protected MooveStrategy creerStrategieDeplacement() {
        // déplacement de base : gauche/droite et ils descendent doucement
        // (on fait un new à chaque fois pour que chaque alien ait sa propre stratégie)
        return new StrategyMooveLV1();
    }

    @Override
    protected ISystemShot creerStrategieTir() {
        // pas de tir
        return new NoAlienShot();
    }
}