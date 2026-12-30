package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;

public class StrategyMooveLV1 implements MooveStrategy {


    @Override
    public void updateSpeedMoove(VaisseauAlien alien) {
            if(alien.toucheLaBordure()){
                alien.setHorizontalSpeed(-alien.getHorizontalSpeed());
                alien.setVerticalSpeed(alien.getVerticalSpeed() * 1.02);
            }
    }


}
