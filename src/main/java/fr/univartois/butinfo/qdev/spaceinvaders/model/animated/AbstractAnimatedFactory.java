package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.bonus.BonusVie;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.AlienShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.ISystemShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.Shot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall.CrumblingWallState;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall.DamagedWallState;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall.Wall;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;

public abstract class AbstractAnimatedFactory implements IAnimatedFactory {

    // retourne la strat de déplacement d'un alien de ce niveau
    protected abstract MooveStrategy creerStrategieDeplacement();

    // retourne la strat de tir d'un alien de ce niveau
    protected abstract ISystemShot creerStrategieTir();

    // Le magasin de sprites, utilisé pour donner une apparence aux objets créés
    protected ISpriteStore spriteStore;

    // Le jeu dans lequel les objets créés vont évoluer
    protected SpaceInvadersGame game;

    @Override
    public void setSpriteStore(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    @Override
    public void setGame(SpaceInvadersGame game) {
        this.game = game;
    }

    @Override
    public IAnimated createAlien(int x, int y) {
        var alien = new VaisseauAlien(game, x, y, spriteStore.getSprite("alien"));

        // demande au niveau quelles strats mettre en place
        alien.setStrategy(creerStrategieDeplacement());
        alien.setShootStrategy(creerStrategieTir());

        // on reprend ce que faisait l'ancienne factory : vitesse + points de vie
        alien.setHorizontalSpeed(100);
        return new HealthDecorator(game, alien, 3);
    }

    @Override
    public IAnimated createShip(int x, int y) {
        var player = new Player(game, x, y, spriteStore.getSprite("ship"));
        // le joueur a 3 points de vie (HealthDecorator de mes camarades)
        return new HealthDecorator(game, player, 3);
    }

    @Override
    public IAnimated createShot(int x, int y) {
        var shot = new Shot(game, x, y, spriteStore.getSprite("shot"));
        shot.setVerticalSpeed(-350); // le tir du joueur monte
        return shot;
    }

    @Override
    public IAnimated createAlienShot(int x, int y) {
        var shot = new AlienShot(game, x, y, spriteStore.getSprite("alien-shot"));
        shot.setVerticalSpeed(250); // le tir des aliens descend
        return shot;
    }

    @Override
    public IAnimated createWall(int x, int y) {
        // un mur a trois états : intact, abîmé, puis presque détruit (patron State)
        var last = new CrumblingWallState(spriteStore.getSprite("empty-bricks"));
        var second = new DamagedWallState(spriteStore.getSprite("cracked-bricks"), last);
        var first = new DamagedWallState(spriteStore.getSprite("bricks"), second);
        return new Wall(game, x, y, first);
    }

    @Override
    public IAnimated createBonus(int x, int topLimit) {
        var ufo = new BonusVie(game, x, topLimit, spriteStore.getSprite("ufo"));
        ufo.setVerticalSpeed(100);
        return ufo;
    }
}
