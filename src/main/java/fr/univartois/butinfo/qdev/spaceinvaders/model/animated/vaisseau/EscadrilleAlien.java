package fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.StrategyMooveLV1;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.shot.Shot;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.List;

public class EscadrilleAlien implements IAnimated {

    private final SpaceInvadersGame game;
    private final List<IAnimated> aliens = new ArrayList<>();
    private IAnimated dernierAlienTouche;
    private MooveStrategy strategy;

    private double horizontalSpeed = 100;
    private double verticalSpeed = 1;

    private final BooleanProperty destroyed = new SimpleBooleanProperty(false);
    private final DoubleProperty x = new SimpleDoubleProperty(0);
    private final DoubleProperty y = new SimpleDoubleProperty(0);
    private final DoubleProperty rotate = new SimpleDoubleProperty(0);
    private final DoubleProperty opacity = new SimpleDoubleProperty(1.0);
    private final ObjectProperty<Sprite> spriteProperty = new SimpleObjectProperty<>();
    private final ObjectProperty<Image> imageProperty = new SimpleObjectProperty<>();

    public EscadrilleAlien(SpaceInvadersGame game) {
        this.game = game;
    }

    public void addAlien(IAnimated alien) {
        aliens.add(alien);
    }

    public void removeAlien(IAnimated alien) {
        aliens.remove(alien);
    }

    public List<IAnimated> getAliens() {
        return aliens;
    }

    public IAnimated getDernierAlienTouche() {
        return dernierAlienTouche;
    }

    public void setStrategy(MooveStrategy strategy) {
        this.strategy = strategy;
    }

    private VaisseauAlien extractVaisseau(IAnimated animated) {
        if (animated instanceof VaisseauAlien alien) {
            return alien;
        }
        if (animated instanceof HealthDecorator decorator && decorator.getPerso() instanceof VaisseauAlien alien) {
            return alien;
        }
        return null;
    }

    @Override
    public boolean onStep(long delta) {
        aliens.removeIf(IAnimated::isDestroyed);
        if (aliens.isEmpty()) {
            return false;
        }

        for (IAnimated alien : new ArrayList<>(aliens)) {
            if (!alien.isDestroyed()) {
                alien.onStep(delta);
            }
        }

        if (!doitInverser()) {
            return false;
        }

        double nouvelleVitesseX = -horizontalSpeed;
        double nouvelleVitesseY = verticalSpeed;

        if (strategy != null && !(strategy instanceof StrategyMooveLV1)) {
            double[] vitesses = vitessesSelonStrategie(nouvelleVitesseX, nouvelleVitesseY);
            nouvelleVitesseX = vitesses[0];
            nouvelleVitesseY = vitesses[1];
        }

        setHorizontalSpeed(nouvelleVitesseX);
        setVerticalSpeed(nouvelleVitesseY);
        return true;
    }

    private boolean doitInverser() {
        for (IAnimated alien : aliens) {
            if (alien.isDestroyed()) {
                continue;
            }
            boolean toucheGauche = alien.getX() <= game.getLeftLimit() && horizontalSpeed < 0;
            boolean toucheDroite = alien.getX() + alien.getWidth() >= game.getRightLimit() && horizontalSpeed > 0;
            if (toucheGauche || toucheDroite) {
                return true;
            }
        }
        return false;
    }

    private double[] vitessesSelonStrategie(double vx, double vy) {
        VaisseauAlien v = extractVaisseau(aliens.get(0));
        if (v == null) {
            return new double[] {vx, vy};
        }

        double ancienneVx = v.getHorizontalSpeed();
        double ancienneVy = v.getVerticalSpeed();
        v.setHorizontalSpeed(vx);
        v.setVerticalSpeed(verticalSpeed);
        strategy.updateSpeedMoove(v);

        if (v.getHorizontalSpeed() != 0) {
            vx = v.getHorizontalSpeed();
        }
        if (v.getVerticalSpeed() != 0) {
            vy = v.getVerticalSpeed();
        }

        v.setHorizontalSpeed(ancienneVx);
        v.setVerticalSpeed(ancienneVy);
        return new double[] {vx, vy};
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {
        dernierAlienTouche = null;
        for (IAnimated alien : aliens) {
            if (!alien.isDestroyed() && alien.isCollidingWith(other)) {
                dernierAlienTouche = alien;
                return true;
            }
        }
        return false;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        IAnimated cible = dernierAlienTouche;
        if (cible == null) {
            for (IAnimated alien : new ArrayList<>(aliens)) {
                if (!alien.isDestroyed() && alien.isCollidingWith(other)) {
                    cible = alien;
                    break;
                }
            }
        }
        if (cible != null) {
            cible.onCollisionWith(other);
            dernierAlienTouche = null;
        }
    }

    @Override
    public boolean objectCollision(Shot shot) {
        for (IAnimated alien : new ArrayList<>(aliens)) {
            if (!alien.isDestroyed() && alien.isCollidingWith(shot) && alien.objectCollision(shot)) {
                dernierAlienTouche = alien;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean alienCollision(VaisseauAlien alien) {
        for (IAnimated membre : aliens) {
            if (!membre.isDestroyed() && membre.alienCollision(alien)) {
                return true;
            }
        }
        return false;
    }



    @Override
    public void setHorizontalSpeed(double speed) {
        this.horizontalSpeed = speed;
        for (IAnimated alien : aliens) {
            alien.setHorizontalSpeed(speed);
        }
    }

    @Override
    public double getHorizontalSpeed() {
        return horizontalSpeed;
    }

    @Override
    public void setVerticalSpeed(double speed) {
        this.verticalSpeed = speed;
        for (IAnimated alien : aliens) {
            alien.setVerticalSpeed(speed);
        }
    }

    @Override
    public double getVerticalSpeed() {
        return verticalSpeed;
    }

    @Override
    public IAnimated self() {
        return this;
    }

    @Override
    public void setX(double xPosition) {
        x.set(xPosition);
    }

    @Override
    public int getX() {
        return aliens.stream()
                .filter(a -> !a.isDestroyed())
                .mapToInt(IAnimated::getX)
                .min()
                .orElse(x.intValue());
    }

    @Override
    public int getY() {
        return aliens.stream()
                .filter(a -> !a.isDestroyed())
                .mapToInt(IAnimated::getY)
                .min()
                .orElse(y.intValue());
    }

    @Override
    public int getWidth() {
        int minX = getX();
        int maxX = aliens.stream()
                .filter(a -> !a.isDestroyed())
                .mapToInt(a -> a.getX() + a.getWidth())
                .max()
                .orElse(minX);
        return Math.max(0, maxX - minX);
    }

    @Override
    public int getHeight() {
        int minY = getY();
        int maxY = aliens.stream()
                .filter(a -> !a.isDestroyed())
                .mapToInt(a -> a.getY() + a.getHeight())
                .max()
                .orElse(minY);
        return Math.max(0, maxY - minY);
    }

    @Override
    public DoubleProperty xProperty() {
        return x;
    }

    @Override
    public void setY(double yPosition) {
        y.set(yPosition);
    }

    @Override
    public DoubleProperty yProperty() {
        return y;
    }

    @Override
    public void setRotate(double rotate) {
        this.rotate.set(rotate);
    }

    @Override
    public double getRotate() {
        return rotate.get();
    }

    @Override
    public DoubleProperty rotateProperty() {
        return rotate;
    }

    @Override
    public DoubleProperty opacityProperty() {
        return opacity;
    }

    @Override
    public void setSprite(Sprite sprite) {
        spriteProperty.set(sprite);
    }

    @Override
    public Sprite getSprite() {
        return spriteProperty.get();
    }

    @Override
    public ObjectProperty<Sprite> spriteProperty() {
        return spriteProperty;
    }

    @Override
    public ObjectProperty<Image> imageProperty() {
        return imageProperty;
    }

    @Override
    public void setDestroyed(boolean destroyed) {
        this.destroyed.set(destroyed);
    }

    @Override
    public boolean isDestroyed() {
        return destroyed.get() || aliens.isEmpty();
    }

    @Override
    public BooleanProperty destroyedProperty() {
        return destroyed;
    }

    @Override
    public void onCreation() {
        aliens.forEach(IAnimated::onCreation);
    }

    @Override
    public void onSpawn() {
        aliens.forEach(IAnimated::onSpawn);
    }

    @Override
    public void onDespawn() {
        aliens.forEach(IAnimated::onDespawn);
    }

    @Override
    public void onDestruction() {
        aliens.forEach(IAnimated::onDestruction);
    }

    @Override
    public boolean isShot() {
        return false;
    }

    @Override
    public boolean isPlayer() {
        return false;
    }

    @Override
    public boolean isAlien() {
        return true;
    }

    @Override
    public boolean isBonnus() {
        return false;
    }

    @Override
    public boolean isLifeBonus() {
        return false;
    }
}
