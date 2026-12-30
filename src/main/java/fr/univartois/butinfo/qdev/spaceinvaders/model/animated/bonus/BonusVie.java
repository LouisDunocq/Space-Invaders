package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.bonus;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.Player;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

public class BonusVie extends Bonnus {

    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite L'instance de {@link Sprite} représentant l'objet animé.
     */
    public BonusVie(
            SpaceInvadersGame game,
            double xPosition, double yPosition,
            Sprite sprite) {

        super(game, xPosition, yPosition, sprite);
    }
    @Override
    public boolean isLifeBonus() {
        return true ;
    }
    @Override
    public void appliquer(Player player) {
        player.gagnerVie();
    }

}
