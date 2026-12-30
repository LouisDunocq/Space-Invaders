/*
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2026 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.qdev.spaceinvaders.model;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import fr.univartois.butinfo.qdev.spaceinvaders.controller.ISpaceInvadersController;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.*;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.EscadrilleAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.HealthDecorator;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.StrategyEscadrilleMoove;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.StrategyMooveLV1;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.animation.AnimationTimer;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * La classe SpaceInvadersGame permet de gérer une partie du jeu Space-Invaders.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class SpaceInvadersGame {
    Random random = new Random();
    /**
     * La vitesse du vaisseau du joueur lorsqu'il se déplace (en pixels/s).
     */
    private static final double SHIP_SPEED = 150;

    /**
     * La temporisation contraignant le temps entre deux tirs successifs (en
     * millisecondes).
     */
    private static final long SHOT_TEMPORIZATION = 200;

    /**
     * La temporisation contraignant le délai entre deux apparitions de bonus.
     */
    private static final long BONUS_TEMPORIZATION = 1000;

    /**
     * La largeur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     */
    private final int width;

    /**
     * La hauteur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     */
    private final int height;

    /**
     * L'instance de {@link ISpriteStore} permettant de créer les {@link Sprite} du jeu.
     */
    private final ISpriteStore spriteStore;

    /**
     * la liste de tous les niveaux : un niveau = une factory, dans l'ordre de difficulté
     */
    private final List<IAnimatedFactory> levels;

    /**
     * l'indice du niveau en cours dans la liste (0 = niveau 1)
     */
    private int currentLevel = 0;

    /**
     * la factory du niveau en cours
     */
    private IAnimatedFactory factory;

    /**
     * Le vaisseau du joueur.
     */
    private IAnimated ship;

    /**
     * Le délai depuis la dernière apparition d'un bonus.
     * Lorsque ce délai atteint 20 secondes, un nouveau bonus peut apparaître.
     */
    private long lastBonusDrop = 0;

    /**
     * Le timestamp du dernier tir.
     * Il permet de s'assurer que le joueur ne tire pas trop souvent.
     */
    private long lastShot = 0;

    /**
     * Le nombre d'aliens encore vivants.
     */
    private int nbRemainingAliens;

    /**
     * Le nombre de vies restantes pour le joueur.
     */
    private final IntegerProperty life = new SimpleIntegerProperty();

    /**
     * Le score du joueur (en nombre d'aliens éliminés).
     */
    private final IntegerProperty score = new SimpleIntegerProperty();

    /**
     * La liste des objets mobiles du jeu.
     */
    private final List<IAnimated> movingObjects = new CopyOnWriteArrayList<>();

    /**
     * La liste des objets animés du jeu.
     */
    private final List<IAnimated> animatedObjects = new CopyOnWriteArrayList<>();

    /**
     * L'animation du jeu, qui permet aux différents objets de se déplacer.
     */
    private final AnimationTimer animation = new GameAnimation(this, movingObjects, animatedObjects);

    /**
     * Le contrôleur du jeu.
     */
    private ISpaceInvadersController controller;

    /**
     * Crée une nouvelle instance de SpaceInvadersGame.
     *
     * @param width La largeur sur laquelle les objets du jeu peuvent se déplacer
     *        (en pixels).
     * @param height La hauteur sur laquelle les objets du jeu peuvent se déplacer
     *        (en pixels).
     * @param spriteStore L'instance de {@link ISpriteStore} permettant de créer les
     *        {@link Sprite} du jeu.
     * @param levels L'instance de {@link IAnimatedFactory} permettant de créer les
     *        objets du jeu.
     */
    public SpaceInvadersGame(int width, int height, ISpriteStore spriteStore,List<IAnimatedFactory> levels) {
        this.width = width;
        this.height = height;
        this.spriteStore = spriteStore;
        this.levels = List.copyOf(levels);
        this.factory = this.levels.get(0); // premier niveau
    }

    /**
     * Associe à cette partie de Space-Invaders le contrôleur gérant l'affichage du jeu.
     *
     * @param controller Le contrôleur de l'application.
     */
    public void setController(ISpaceInvadersController controller) {
        this.controller = controller;
    }

    /**
     * Donne la largeur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     *
     * @return La largeur du jeu.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Donne la limite à gauche pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite à gauche pour la position des objets mobiles du jeu.
     */
    public int getLeftLimit() {
        return 10;
    }

    /**
     * Donne la limite à droite pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite à droite pour la position des objets mobiles du jeu.
     */
    public int getRightLimit() {
        return width - 10;
    }

    /**
     * Donne la hauteur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     *
     * @return La hauteur du jeu.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Donne la limite en haut pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite en haut pour la position des objets mobiles du jeu.
     */
    public int getTopLimit() {
        return 10;
    }

    /**
     * Donne la limite en bas pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite en bas pour la position des objets mobiles du jeu.
     */
    public int getBottomLimit() {
        return height - 100;
    }

    /**
     * Prépare une partie de Space-Invaders sur le contrôleur de l'application.
     */
    public void prepare() {
        factory.setSpriteStore(spriteStore);
        factory.setGame(this);

        controller.setSpriteStore(spriteStore);
        controller.prepare();
        controller.bindScore(score);
        controller.bindLife(life);
    }

    /**
     * Démarre cette partie de Space-Invaders.
     * Cette méthode permet également de redémarrer une nouvelle partie.
     */
    public void start() {
        selectLevel(0); // on démarre au niveau 0
        initStatistics();
        createAnimated();
        animation.start();
    }

    /**
     * Crée les différents objets animés présents au début de la partie.
     */
    private void createAnimated() {
        clearAnimated();

        ship = factory.createShip(getLeftLimit(), getBottomLimit());
        addMoving(ship);

        int wallY = getBottomLimit() - 80;
        for (int i = 1; i <= 3; i++) {
            addAnimated(factory.createWall(i * width / 4, wallY));
        }

        EscadrilleAlien escadrille = new EscadrilleAlien(this);
        escadrille.setHorizontalSpeed(100);
        escadrille.setVerticalSpeed(1);
        escadrille.setStrategy(new StrategyMooveLV1());

        int cols = 6;
        int rows = 3;
        int spacingX = 10;
        int spacingY = 10;

        int startX = getLeftLimit() + 20;
        int startY = getTopLimit() + 10;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                IAnimated probe = factory.createAlien(0, 0);
                int alienW = probe.getWidth();
                int alienH = probe.getHeight();

                int posX = startX + c * (alienW + spacingX);
                int posY = startY + r * (alienH + spacingY);

                IAnimated alien = factory.createAlien(posX, posY);

                // Baisse la vie à 2 si l'alien est décoré avec HealthDecorator
                if (alien instanceof HealthDecorator decorator) {
                    while (decorator.getPoint() > 2) {
                        decorator.damage();
                    }
                }

                VaisseauAlien vaisseau = extraireVaisseau(alien);
                if (vaisseau != null) {
                    vaisseau.setStrategy(new StrategyEscadrilleMoove());
                    vaisseau.setHorizontalSpeed(escadrille.getHorizontalSpeed());
                    vaisseau.setVerticalSpeed(escadrille.getVerticalSpeed());
                }

                escadrille.addAlien(alien);
                controller.addAnimated(alien);
                alien.onSpawn();
                nbRemainingAliens++;
            }
        }

        animatedObjects.add(escadrille);
    }

    private VaisseauAlien extraireVaisseau(IAnimated animated) {
        if (animated instanceof VaisseauAlien vaisseau) {
            return vaisseau;
        }
        if (animated instanceof HealthDecorator decorator && decorator.getPerso() instanceof VaisseauAlien vaisseau) {
            return vaisseau;
        }
        return null;
    }

    /**
     * Initialise les statistiques de cette partie.
     */
    private void initStatistics() {
        life.set(3);
        score.set(0);
        nbRemainingAliens = 0;
    }

    /**
     * Modifie l'état du jeu après un certain délai.
     *
     * @param timeDelta Le temps écoulé depuis la dernière mise à jour du jeu
     *        (en millisecondes).
     */
    public void onStep(long timeDelta) {
        lastBonusDrop += timeDelta;
        if (lastBonusDrop >= BONUS_TEMPORIZATION) {
            dropBonus();
            lastBonusDrop = 0;
        }
    }

    /**
     * Fait apparaître aléatoirement un bonus.
     * Cette méthode est appelée régulièrement, avec un délai de
     * {@link #BONUS_TEMPORIZATION} entre chaque appel.
     *
     * @see #onStep(long)
     */
    private void dropBonus() {
        int x = getLeftLimit() + random.nextInt(getRightLimit() - getLeftLimit());
        IAnimated bonus = factory.createBonus(x, getTopLimit());
        addMoving(bonus);
    }

    public int getNbRemainingAliens() {
        return nbRemainingAliens;
    }

    public void addPlayerLife(int amount) {
        life.set(life.get() + amount);
    }

    /**
     * Déplace le vaisseau du joueur vers la gauche.
     */
    public void moveLeft() {
        ship.setHorizontalSpeed(-SHIP_SPEED);
    }

    /**
     * Déplace le vaisseau du joueur vers la droite.
     */
    public void moveRight() {
        ship.setHorizontalSpeed(SHIP_SPEED);
    }

    /**
     * Arrête le déplacement du vaisseau du joueur.
     */
    public void stopMoving() {
        ship.setHorizontalSpeed(0);
    }

    /**
     * Déclenche un tir depuis le vaisseau du joueur.
     * Cette méthode est sans effet si le délai entre deux tirs n'est pas atteint.
     */
    public void fireShot() {
        long now = System.currentTimeMillis();
        if (now-lastShot < SHOT_TEMPORIZATION) {
            return;
        }
        lastShot = now;
        var shot = factory.createShot(ship.getX(), ship.getY());
        shot.setY(ship.getY()-(double)shot.getHeight());
        addMoving(shot);
    }

    /**
     * Met à jour le score du joueur lorsqu'un alien est tué.
     * Si c'était le dernier, le joueur gagne la partie.
     *
     * @param alien L'alien qui a été tué.
     */
    public void alienIsDead(IAnimated alien) {
        removeAnimated(alien);
        score.set(score.get() + 1);
        nbRemainingAliens= nbRemainingAliens -1;
        if (nbRemainingAliens == 0) {
            if (currentLevel + 1 < levels.size()) { // si reste au moins un niveau
                goToNextLevel();  // niveau suivant
            } else { // sinon victoire
                animation.stop();
                stopMoving();
                controller.gameOver("Vous avez gagné !");
            }
        }
    }

    /**
     * Passe au niveau suivant
     */
    private void goToNextLevel() {
        selectLevel(currentLevel + 1);
        createAnimated();
    }

    /**
     * Choisit le niveau à jouer
     */
    private void selectLevel(int level) {
        currentLevel = level;
        factory = levels.get(level);
        factory.setSpriteStore(spriteStore);
        factory.setGame(this);
    }

    /**
     * Réduit la vie du joueur, et interrompt la partie si elle atteint 0.
     */
    public void reducePlayerLife() {
        life.set(life.get() - 1);
        if (life.get() <= 0) {
            playerIsDead();
        }
    }

    /**
     * Augmente la vie du joueur.
     */
    public void addPlayerLife() {
        life.set(life.get() + 1);
    }

    /**
     * Termine la partie lorsque le joueur est tué.
     */
    public void playerIsDead() {
        animation.stop();
        stopMoving();
        controller.gameOver("Le joueur est mort");
    }

    /**
     * Termine la partie lorsque les aliens atteignent la planète.
     */
    public void alienReachedPlanet() {
        animation.stop();
        stopMoving();
        controller.gameOver("Les aliens ont envahi la planète");
    }

    /**
     * Ajoute un objet mobile dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addMoving(IAnimated object) {
        movingObjects.add(object);
        addAnimated(object);
    }

    /**
     * Ajoute un objet animé dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addAnimated(IAnimated object) {
        animatedObjects.add(object);
        controller.addAnimated(object);
        object.onSpawn();
    }

    /**
     * Supprime un objet animé dans le jeu.
     *
     * @param object L'objet à supprimer.
     */
    public void removeAnimated(IAnimated object) {
        animatedObjects.remove(object);
        movingObjects.remove(object);
        object.onDespawn();
        object.onDestruction();
    }

    /**
     * Supprime tous les objets animés dans le jeu.
     */
    private void clearAnimated() {
        for (var animated : animatedObjects) {
            animated.onDespawn();
            animated.onDestruction();
        }
        animatedObjects.clear();
        movingObjects.clear();
    }

    public void fireAlienShot(IAnimated alien) {
       addMoving(factory.createAlienShot(alien.getX(), alien.getY() + alien.getHeight()));
    }

    public IAnimated getShip() {
        return ship;
    }



}
