# *Space-Invaders* en JavaFX

## Description

Ce projet fournit une implémentation de base du jeu *Space-Invaders* en
*JavaFX*.
Pour pouvoir développer votre propre implémentation de ce projet, vous devez
en créer une **bifurcation** en cliquant sur le bouton `Fork` en haut à droite
de cette page.

Lorsque ce sera fait, vous pourrez inviter les membres de votre groupe en tant
que *Developer* pour vous permettre de travailler ensemble sur ce projet.

## Consignes

Vous pouvez retrouver ci-dessous les liens vers les sujets de TP vous guidant
dans le développement de votre projet :

- [Lancement du projet *Space-Invaders*](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP03)
- [Des patrons de conception dans *Space-Invaders* (1)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP04)
- [Des patrons de conception dans *Space-Invaders* (2)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP05)
- [Des patrons de conception dans *Space-Invaders* (3)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP06)
- [Bonnes pratiques de la POO dans le projet *Space-Invaders*](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP07)

## Fonctionnement du jeu

Le projet consiste à développer une version du célèbre jeu **Space Invaders** en JavaFX.

Le joueur contrôle un vaisseau spatial et doit éliminer les aliens présents à l'écran tout en évitant leurs attaques.

Le jeu propose notamment les fonctionnalités suivantes :

- Déplacement du vaisseau vers la gauche et vers la droite.
- Possibilité de tirer des projectiles pour éliminer les aliens.
- Déplacement et animation des différents éléments du jeu.
- Détection des collisions entre les objets.
- Gestion du score du joueur.
- Gestion du nombre de vies restantes.
- Détection de la fin de partie lorsque le joueur n'a plus de vies ou lorsque les aliens atteignent la planète.
- Possibilité de réinitialiser une partie.

## Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java | Langage de programmation |
| JavaFX | Création de l'interface graphique et gestion des animations |
| Gradle | Gestion des dépendances et automatisation de la compilation |
| Git | Gestion des versions du projet |
| GitLab | Hébergement du dépôt et travail collaboratif |

## Installation et lancement

Le projet peut être exécuté de deux manières : directement à partir des sources avec Gradle ou à l'aide de l'exécutable généré avec `jpackage`.

### Prérequis

Pour compiler et exécuter le projet depuis les sources, les outils suivants sont nécessaires :

- **Java JDK 25.0.1 LTS**
- **Gradle** (ou le Gradle Wrapper fourni avec le projet).

### 1. Récupération du projet

Cloner le dépôt Git :

```bash
git clone https://github.com/LouisDunocq/Space-Invaders
```

Se déplacer dans le dossier du projet :

```bash
cd Space-Invaders
```

### 2. Compilation du projet

Pour compiler le projet avec Gradle, utiliser le Gradle Wrapper :

**Sous Linux / macOS :**

```bash
./gradlew build
```

**Sous Windows :**

```bash
gradlew.bat build
```

Cette commande permet de compiler le projet et de vérifier que celui-ci ne contient pas d'erreurs de compilation.

### 3. Lancement depuis Gradle

Pour démarrer le jeu directement depuis les sources :

**Sous Linux / macOS :**

```bash
./gradlew run
```

**Sous Windows :**

```bash
gradlew.bat run
```

### 4. Lancement de l'exécutable

Une version exécutable du jeu est également générée à l'aide de `jpackage`.

Après compilation et génération du package, retrouver l'application dans le dossier :

```text
build/
└── jpackage/
    └── Space Invaders/
        └── ...
```

Il suffit ensuite de lancer l'exécutable présent dans ce dossier pour démarrer le jeu, sans avoir à passer par Gradle.

*Remarque : le contenu exact du dossier généré par jpackage dépend du système d'exploitation utilisé.*

## Équipe de développement

Ce projet a été réalisé en groupe de cinq étudiants dans le cadre de notre deuxième année de BUT Informatique.

| Membre       | Linkedin    |
|--------------|-------------|
| BRICHARD Lucas   | https://www.linkedin.com/in/lucas-brichard-81ba62348/ |
| DELEAU Tom   | https://www.linkedin.com/in/tom-deleau-lens/ |
| DUNOCQ Louis | https://www.linkedin.com/in/louis-dunocq/ |
| HALIPRE Hugo | https://www.linkedin.com/in/hugo-halipr%C3%A9/ |
| NYS Eva      | https://www.linkedin.com/in/eva-nys-lens/ |

**Professeur encadrant :** Ce projet a été réalisé sous l'encadrement de [M.Wallon](https://www.linkedin.com/in/romain-wallon-56b3bb282/) et [M.Donné](https://www.linkedin.com/in/dylan-donne/).

## Contexte pédagogique

Ce projet a été réalisé dans le cadre des travaux pratiques du cours d'**IHM (Interaction Homme-Machine)** en deuxième année de BUT Informatique.

Il nous a permis de mettre en pratique nos connaissances en programmation orientée objet, en conception logicielle et en développement d'interfaces graphiques avec JavaFX.

Le travail a été réalisé en équipe de cinq étudiants, avec l'utilisation de Git et GitLab pour assurer le suivi du développement et le travail collaboratif.
## Diagramme de classes

```plantuml
hide empty members

' --------------------------------------- '
' Gestion des images du jeu (les sprites) '
' --------------------------------------- '

abstract class Sprite {
    - imageProperty : ObjectBinding<Image>

    # Sprite(imageProperty : ObjectBinding<Image>)
    + getWidth() : int
    + getHeight() : int
    + imageProperty() : ObjectBinding<Image>
    + {abstract} destroy() : void
}

class StaticSprite extends Sprite {
    - StaticSprite(imageProperty : ObjectBinding<Image>)
    + {static} newInstance(image : Image) : Sprite
    + destroy() : void
}

class AnimatedSprite extends Sprite {
    - timeline : Timeline

    - AnimatedSprite(imageProperty : ObjectBinding<Image>, timeline : Timeline)
    + {static} newInstance(images : ObservableList<Image>, frameRate : int) : Sprite
    + destroy() : void
}

interface ISpriteStore {
    + {static} DEFAULT_SPRITE_SIZE : int
    + {static} DEFAULT_FRAME_RATE : int

    + {abstract} getSprite(identifier : String) : Sprite
    + getSprite(identifiers : String[]) : Sprite
    + getSprite(frameRate : int, identifiers : String[]) : Sprite
    + getSprite(identifiers : List<String>) : Sprite
    + {abstract} getSprite(frameRate : int, identifiers : List<String>) : Sprite
    + getSpriteSize() : int
}

class SpriteStore implements ISpriteStore {
    - spriteCache : Map<String, Sprite>

    + getSprite(identifier : String) : Sprite
    + getSprite(frameRate : int, identifiers : List<String>) : Sprite
    - loadImage(name : String) : Image
}

ISpriteStore --> Sprite : << crée >>

' -------------------- '
' Gestion de la partie '
' -------------------- '

class SpaceInvadersGame {
    + {static} SHIP_SPEED : double
    + {static} SHOT_TEMPORIZATION : long
    - width : int
    - height : int
    - spriteStore : ISpriteStore
    - factory : IAnimatedFactory
    - ship : IAnimated
    - lastShot : long
    - nbRemainingAliens : int
    - life : IntegerProperty
    - score : IntegerProperty
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - animation : AnimationTimer
    - controller : ISpaceInvadersController

    + SpaceInvadersGame(width : int, height : int, spriteStore : ISpriteStore, factory : IAnimatedFactory)
    + setController(controller : ISpaceInvadersController) : void
    + getWidth() : int
    + getLeftLimit() : int
    + getRightLimit() : int
    + getHeight() : int
    + getTopLimit() : int
    + getBottomLimit() : int
    + prepare() : void
    + start() : void
    - createAnimated() : void
    - initStatistics() : void
    - spawnAnimated(animated : IAnimated): void
    + moveLeft() : void
    + moveRight() : void
    + stopMoving() : void
    + fireShot() : void
    + alienIsDead() : void
    + reducePlayerLife() : void
    + playerIsDead() : void
    + alienReachedPlanet() : void
    + addMoving(object : IAnimated) : void
    + addAnimated(object : IAnimated) : void
    + removeAnimated(object : IAnimated) : void
    - clearAnimated() : void
}

interface IAnimated {
    + {abstract} getWidth() : int
    + {abstract} getHeight() : int
    + {abstract} setX(xPosition : double) : void
    + {abstract} getX() : int
    + {abstract} xProperty() : DoubleProperty
    + {abstract} setY(yPosition : double) : void
    + {abstract} getY() : int
    + {abstract} yProperty() : DoubleProperty
    + {abstract} setRotate(double rotate) : void
    + {abstract} getRotate() : double
    + {abstract} rotateProperty() : DoubleProperty
    + {abstract} setHorizontalSpeed(speed : double) : void
    + {abstract} getHorizontalSpeed() : double
    + {abstract} setVerticalSpeed(speed : double) : void
    + {abstract} getVerticalSpeed() : double
    + {abstract} setSprite(sprite : Sprite) : void
    + {abstract} getSprite() : Sprite
    + {abstract} spriteProperty() : ObjectProperty<Sprite>
    + {abstract} imageProperty() : ObjectProperty<Image>
    + {abstract} setDestroyed(destroyed : boolean) : void
    + {abstract} isDestroyed() : boolean
    + {abstract} destroyedProperty() : BooleanProperty
    + {abstract} onCreation() : void
    + {abstract} onSpawn() : void
    + {abstract} onStep(timeDelta : long) : boolean
    + {abstract} isCollidingWith(other : IAnimated) : boolean
    + {abstract} onCollisionWith(other : IAnimated) : void
    + {abstract} onDespawn() : void
    + {abstract} onDestruction() : void
    + {abstract} self() : IAnimated
}

interface IAnimatedFactory {
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} createAlien(x : int, y : int) : IAnimated
    + {abstract} createShip(x : int, y : int) : IAnimated
    + {abstract} createShot(x : int, y : int) : IAnimated
}

interface ISpaceInvadersController {
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} prepare(map : GameMap) : void
    + {abstract} bindScore(scoreProperty : IntegerExpression) : void
    + {abstract} bindLife(lifeProperty : IntegerExpression) : void
    + {abstract} addAnimated(movable : IAnimated) : void
    + {abstract} gameOver(endMessage : String) : void
    + {abstract} reset() : void
}

class GameAnimation {
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - previousTimestamp : long

    + GameAnimation(movingObjects : List<IAnimated>, animatedObjects : List<IAnimated>)
    + start(): void
    + handle(now : long) : void
    - updateObjects(delta : long) : void
    - checkCollisions() : void
}

SpaceInvadersGame o-- "1" ISpriteStore
SpaceInvadersGame *-- "1" IAnimatedFactory
SpaceInvadersGame o-- "*" IAnimated
SpaceInvadersGame *-- "1" GameAnimation
SpaceInvadersGame *-- "1" ISpaceInvadersController

IAnimatedFactory o-- "1" ISpriteStore
IAnimatedFactory *-- "1" SpaceInvadersGame
IAnimatedFactory --> IAnimated : << crée >>

GameAnimation o-- "*" IAnimated

' --------------------------------- '
' Gestion de base des objets animés '
' --------------------------------- '

abstract class AbstractAnimated implements IAnimated {
    # game : SpaceInvadersGame
    # xPosition : DoubleProperty
    # yPosition : DoubleProperty
    # rotated : DoubleProperty
    # horizontalSpeed : double
    # verticalSpeed : double
    # destroyed : BooleanProperty
    # sprite : ObjectProperty<Sprite>
    # image : ObjectProperty<Image>

    # AbstractAnimated(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    + getWidth() : int
    + getHeight() : int
    + setX(xPosition : double) : void
    + getX() : int
    + xProperty() : DoubleProperty
    + setY(yPosition : double) : void
    + getY() : int
    + yProperty() : DoubleProperty
    + setRotate(double rotate) : void
    + getRotate() : double
    + rotateProperty() : DoubleProperty
    + setHorizontalSpeed(speed : double) : void
    + getHorizontalSpeed() : double
    + setVerticalSpeed(speed : double) : void
    + getVerticalSpeed() : double
    + setSprite(sprite : Sprite) : void
    + getSprite() : Sprite
    + spriteProperty() : ObjectProperty<Sprite>
    + imageProperty() : ObjectProperty<Image>
    + setDestroyed(destroyed : boolean) : void
    + isDestroyed() : boolean
    + destroyedProperty() : BooleanProperty
    + onCreation() : void
    + onSpawn() : void
    + onStep(delta : long) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + onDespawn() : void
    + onDestruction() : void
    + self() : IAnimated
    + hashCode() : int
    + equals(obj : Object) : boolean
}

AbstractAnimated o-- "1" SpaceInvadersGame
AbstractAnimated o-- "1" Sprite

' ----------------- '
' Contrôleur JavaFX '
' ----------------- '

class SpaceInvadersController implements ISpaceInvadersController {
    - game : SpaceInvadersGame
    - spriteStore : ISpriteStore
    - stage : Stage
    - backgroundPane : GridPane
    - animatedPane : Pane
    - message : Label
    - score : Label
    - life : Label
    - started : boolean

    + setGame(game : SpaceInvadersGame) : void
    + setStage(stage : Stage) : void
    - addKeyListeners() : void
    + prepare(map : GameMap) : void
    - createBackground(map : GameMap) : void
    + bindScore(scoreProperty : IntegerExpression) : void
    + bindLife(lifeProperty : IntegerExpression) : void
    + addAnimated(animated : IAnimated) : void
    + gameOver(endMessage : String) : void
    + reset() : void
}

SpaceInvadersController *-- "1" SpaceInvadersGame
SpaceInvadersController o-- "1" ISpriteStore
```
Chef de projet: Tom Deleau

## Tâches réalisées

### Jalon n°1 - TP n°3

| Fonctionnalité                             | Terminée ? | Auteur(s) |
| ------------------------------------------ |------------|-----------|
| Représentation d'un tir                    | Oui        | Tom       |
| Représentation du vaisseau du joueur       | Oui        | Hugo      |
| Représentation d'un vaisseau alien         | Oui        | Eva       |
| Gestion des collisions spécifiques         | Oui        | Tom       |
| Création des différents éléments du jeu    | Oui        |           |
| Intégration des vaisseaux dans la partie   | Oui        |           |
| Gestion du tir allié                       | Oui        | Tom       |
| Gestion de la fin de partie                | Oui        | Eva       |




### Jalon n°2 - TP n°4
| Fonctionnalité                                                          | Terminée ? | Auteur(s) |
|-------------------------------------------------------------------------|------------|-----------|
| Déplacements : patron de conception (Strategy)                          | Oui        | Tom       |
| Déplacements : code préliminaire (interface, attributs)                 | Oui        | Tom       |
| Déplacements : variante 1, déplacement actuel (droite-gauche)           | Oui        | Tom       |
| Déplacements : variante 2, déplacement aléatoire                        | Oui        | Tom       |
| Déplacements : variante 3, acceleration progresive                      | Oui        | Lucas     |
| Déplacements : variante 4, deplacement en vague                         | Oui        | Lucas     |
| Déplacements : variante 5, deplacement aleatoire + descentes en piquées | Oui        | Lucas     |
| Tirs aliens : patron de conception (Strategy)                           | Oui        | Hugo      |
| Tirs aliens : code préliminaire (interface, attributs)                  | Oui        | Hugo      |
| Tirs aliens : méthodes dans SpaceInvadersGame et IAnimatedFactory       | Oui        | Hugo      |
| Tirs aliens : variante 1, comportement actuel                           | Oui        | Hugo      |
| Tirs aliens : variante 2, tir aléatoire (probabilité 1/n)               | Oui        | Hugo      |
| Tirs aliens : variante 3, au choix                                      | Oui        | Hugo      |

### Jalon n°3 - TP n°5

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)    |
| ------------------------------------------ |------------------------|------------|--------------|
| Gestion des points de vie des aliens       | decorateur             | Oui        | Eva, Lucas   |
| Gestion des points de vie du joueur        | decorateur             | Oui        | Eva, Lucas   |
| Gestion de l'invulnérabilité               |                        | Oui        | Louis, Lucas |
| Implémentation de la vulnérabilité         |                        | Oui        | Louis, Lucas |
| Implémentation de l'invulnérabilité        |                        | Oui        | Louis, Lucas |
| Gestion des bonus                          |                        | Oui        | Tom          |
| Implémentation du bonus de vie             |                        | Oui        | Tom          |
| Implémentation du bonus d'invulnérabilité  |                        | Oui        | Tom          |
| Gestion des murs de protection             |                        | Oui        | Hugo         |
| Implémentation des dégradations des murs   |                        | Oui        | Hugo         |

### Jalon n°4 - TP n°6

| Fonctionnalité                                         | Patron de Conception ? | Terminée ? | Auteur(s) |
| ------------------------------------------------------ |------------------------|------------|-----------|
| Définition d'un seul `SpriteStore`                     |                        | Oui        | Tom       |
| Définition d'une seule instance quand c'est possible   |                        | Oui        |           |
| Implémentation du déplacement des aliens en escadrille | composite              | Oui        | Lucas     |
| Implémentation du changement de déplacement des aliens | composite              | Oui        | Eva       |
| Implémentation du changement de tir des aliens         |                        | Oui        | Hugo      |
| Implémentation des différents niveau du jeu            |                        | Oui        | Louis     |

### Jalon n°5 - TP n°7

| Fonctionnalité                         | Terminée ? | Auteur(s) |
|----------------------------------------|------------|-----------|
| Correction des avertissements          | Oui        |           |
| Correction des défauts sur *SonarQube* | Oui        | Tom       |
| Rangement des classes en paquetages    | Oui        | Hugo      |
| Modularisation du projet               | Oui        | Hugo      |
| Amelioration de l'éxécutable           | Oui        | Louis     |
