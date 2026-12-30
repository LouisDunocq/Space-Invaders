package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.MooveStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.VaisseauAlien;

import java.util.List;
import java.util.Random;

/**
 * Composite : applique une variante de déplacement choisie aléatoirement,
 * et en change à chaque fois que l'alien atteint une extrémité de l'écran.
 */
public class StrategyMooveCompositeRandom implements MooveStrategy {

    private final List<MooveStrategy> strategies;
    private final Random rand = new Random();

    private MooveStrategy current;
    private boolean etaitSurLaBordure = false;

    /**
     * @param strategies Les variantes parmi lesquelles choisir (au moins une).
     *                   Chaque alien doit avoir ses propres instances, car
     *                   certaines variantes ont un état interne.
     */
    public StrategyMooveCompositeRandom(List<MooveStrategy> strategies) {
        if (strategies.isEmpty()) {
            throw new IllegalArgumentException("Il faut au moins une stratégie");
        }
        this.strategies = List.copyOf(strategies);
        this.current = choisirAleatoirement();
    }

    @Override
    public void updateSpeedMoove(VaisseauAlien alien) {
        boolean surLaBordure = alien.toucheLaBordure();

        // On change de variante uniquement quand la bordure vient d'être atteinte,
        // pour ne pas rechanger à chaque pas tant que l'alien y reste.
        if (surLaBordure && !etaitSurLaBordure) {
            current = choisirAleatoirement();
        }
        etaitSurLaBordure = surLaBordure;

        current.updateSpeedMoove(alien);
    }

    private MooveStrategy choisirAleatoirement() {
        return strategies.get(rand.nextInt(strategies.size()));
    }
}