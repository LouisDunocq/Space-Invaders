package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.bonus.BonusInvulnerabilite;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.bonus.BonusVie;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall.CrumblingWallState;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall.DamagedWallState;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.wall.Wall;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;

import java.util.List;
import java.util.Random;

public final class SpaceInvadersAnimatedFactory implements IAnimatedFactory {
    private static final SpaceInvadersAnimatedFactory INSTANCE = new SpaceInvadersAnimatedFactory();
    private ISpriteStore spriteStore;

    private SpaceInvadersGame game;
    private final Random random = new Random();

    private SpaceInvadersAnimatedFactory() {}
    public static SpaceInvadersAnimatedFactory getInstance() {
        return INSTANCE;
    }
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
        alien.setShootStrategy(new RandomCompositeShot(List.of(
                new RandomAlienShot(),
                new InteligentAlienShot(game))));
        alien.setHorizontalSpeed(100);
        return new HealthDecorator(game, alien, 3);
    }

    @Override
    public IAnimated createAlienShot(int x, int y) {
        var shot = new AlienShot(game, x, y, spriteStore.getSprite("alien-shot"));
        shot.setVerticalSpeed(250);
        return shot;
    }

    @Override
    public IAnimated createShip(int x, int y) {
        var player = new Player(game, x, y, spriteStore.getSprite("ship"));
        var decorator = new HealthDecorator(game, player, 3);
        player.setHealthDecorator(decorator);
        return decorator;
        }

    @Override
    public IAnimated createShot(int x, int y) {

        var shot = new Shot(game, x, y, spriteStore.getSprite("shot"));
        shot.setVerticalSpeed(-350);
        return shot;

    }

    @Override
    public IAnimated createWall(int x, int y) {
        var last = new CrumblingWallState(spriteStore.getSprite("empty-bricks"));
        var second = new DamagedWallState(spriteStore.getSprite("cracked-bricks"), last);
        var first = new DamagedWallState(spriteStore.getSprite("bricks"), second);
        return new Wall(game, x, y, first);
    }

    @Override
    public IAnimated createBonus(int x, int topLimit) {

        var ufo = random.nextBoolean()? new BonusInvulnerabilite(game, x, topLimit, spriteStore.getSprite("ufo")) : new BonusVie(game, x, topLimit, spriteStore.getSprite("ufo"));

        ufo.setVerticalSpeed(60);
        return ufo;
    }

}
