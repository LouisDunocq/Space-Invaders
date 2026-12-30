package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau;

import fr.univartois.butinfo.qdev.spaceinvaders.model.etat.EtatInvulnerable;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.AlienShot;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.Shot;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

public class HealthDecorator implements IAnimated {

    private int point;
    private final IAnimated perso;
    private final SpaceInvadersGame game;
    private IAnimated lastShot = null;

    public HealthDecorator(SpaceInvadersGame game, IAnimated perso, int point) {
        this.game = game;
        this.perso = perso;
        this.point = point;
    }

    public int getPoint() {
        return point;
    }

    public void damage() {
        point--;
        if (perso.isPlayer()) {
            game.reducePlayerLife();
            if (perso instanceof Player player && !(player.getEtat() instanceof EtatInvulnerable)) {
                player.setOpacity(0.4);
                player.setEtat(new EtatInvulnerable(player));
            }
        } else if (point <= 0) {
            game.alienIsDead(this);
        }
    }

    public IAnimated getPerso() {
        return perso;
    }

    public void heal() {
        point++;
        if (perso.isPlayer()) {
            game.addPlayerLife();
        }
    }

    private void toucherAlien(IAnimated shot) {
        lastShot = shot;
        damage();
        shot.setDestroyed(true);
        game.removeAnimated(shot);
    }

    private void toucherJoueur(IAnimated shot) {
        lastShot = shot;
        shot.setDestroyed(true);
        game.removeAnimated(shot);
        if (perso instanceof Player player) {
            player.recevoirTir();
        } else {
            damage();
        }
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (other.isShot() && !other.isDestroyed() && other != lastShot) {
            if (this.isAlien() && !(other instanceof AlienShot)) {
                toucherAlien(other);
            } else if (this.isPlayer() && (other instanceof AlienShot)) {
                toucherJoueur(other);
            }
        } else if (!other.isShot()) {
            perso.onCollisionWith(other);
        }
    }

    @Override
    public boolean objectCollision(Shot shot) {
        if (!shot.isDestroyed() && shot != lastShot && this.isCollidingWith(shot)) {
            if (this.isAlien() && !(shot instanceof AlienShot)) {
                toucherAlien(shot);
                return true;
            } else if (this.isPlayer() && (shot instanceof AlienShot)) {
                toucherJoueur(shot);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean alienCollision(VaisseauAlien alien) {
        return perso.alienCollision(alien);
    }

    @Override
    public IAnimated self() {
        return this;
    }

    @Override
    public int getWidth() {
        return perso.getWidth();
    }

    @Override
    public int getHeight() {
        return perso.getHeight();
    }

    @Override
    public void setX(double xPosition) {
        perso.setX(xPosition);
    }

    @Override
    public int getX() {
        return perso.getX();
    }

    @Override
    public DoubleProperty xProperty() {
        return perso.xProperty();
    }

    @Override
    public void setY(double yPosition) {
        perso.setY(yPosition);
    }

    @Override
    public int getY() {
        return perso.getY();
    }

    @Override
    public DoubleProperty yProperty() {
        return perso.yProperty();
    }

    @Override
    public void setRotate(double rotate) {
        perso.setRotate(rotate);
    }

    @Override
    public double getRotate() {
        return perso.getRotate();
    }

    @Override
    public DoubleProperty rotateProperty() {
        return perso.rotateProperty();
    }

    @Override
    public DoubleProperty opacityProperty() {
        return perso.opacityProperty();
    }

    @Override
    public void setHorizontalSpeed(double speed) {
        perso.setHorizontalSpeed(speed);
    }

    @Override
    public double getHorizontalSpeed() {
        return perso.getHorizontalSpeed();
    }

    @Override
    public void setVerticalSpeed(double speed) {
        perso.setVerticalSpeed(speed);
    }

    @Override
    public double getVerticalSpeed() {
        return perso.getVerticalSpeed();
    }

    @Override
    public void setSprite(Sprite sprite) {
        perso.setSprite(sprite);
    }

    @Override
    public Sprite getSprite() {
        return perso.getSprite();
    }

    @Override
    public ObjectProperty<Sprite> spriteProperty() {
        return perso.spriteProperty();
    }

    @Override
    public ObjectProperty<Image> imageProperty() {
        return perso.imageProperty();
    }

    @Override
    public void setDestroyed(boolean destroyed) {
        perso.setDestroyed(destroyed);
    }

    @Override
    public boolean isDestroyed() {
        return perso.isDestroyed();
    }

    @Override
    public BooleanProperty destroyedProperty() {
        return perso.destroyedProperty();
    }

    @Override
    public void onCreation() {
        perso.onCreation();
    }

    @Override
    public void onSpawn() {
        perso.onSpawn();
    }

    @Override
    public boolean onStep(long timeDelta) {
        return perso.onStep(timeDelta);
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {
        return perso.isCollidingWith(other);
    }

    @Override
    public void onDespawn() {
        perso.onDespawn();
    }

    @Override
    public void onDestruction() {
        perso.onDestruction();
    }

    @Override
    public boolean isShot() {
        return perso.isShot();
    }

    @Override
    public boolean isPlayer() {
        return perso.isPlayer();
    }

    @Override
    public boolean isAlien() {
        return perso.isAlien();
    }

    @Override
    public boolean isBonnus() {
        return perso.isBonnus();
    }

    @Override
    public boolean isLifeBonus() {
        return false;
    }
}