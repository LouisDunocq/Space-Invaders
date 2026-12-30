package fr.univartois.butinfo.qdev.spaceinvaders.model.etat;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.Player;
import fr.univartois.butinfo.qdev.spaceinvaders.model.etat.EtatInvulnerable;
import fr.univartois.butinfo.qdev.spaceinvaders.model.etat.EtatJoueur;

public class EtatVulnerable implements EtatJoueur {

    private final Player vaisseau;

    public EtatVulnerable(Player vaisseau) {
        this.vaisseau = vaisseau;
    }

    @Override
    public void recevoirTir() {
        // Active d'abord l'invulnérabilité pour éviter tout double déclenchement
        vaisseau.setEtat(new EtatInvulnerable(vaisseau));
        vaisseau.perdreVie();
    }

    @Override
    public void onStep() {
        // Rien à faire : être vulnérable ne dépend pas du temps
    }
}