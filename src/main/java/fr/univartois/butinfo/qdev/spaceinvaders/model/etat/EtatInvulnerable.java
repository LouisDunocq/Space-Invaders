package fr.univartois.butinfo.qdev.spaceinvaders.model.etat;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.vaisseau.Player;

public class EtatInvulnerable implements EtatJoueur {

    // Durée invulnerabilité
    private static final int DUREE_MAX = 400;

    private final Player vaisseau;

    private int compteur = 0;

    public EtatInvulnerable(Player vaisseau) {
        this.vaisseau = vaisseau;
    }

    @Override
    public void recevoirTir() {
        // Invulnérable : le tir n'a aucun effet
    }

    @Override
    public void onStep() {
        compteur++;

        vaisseau.setOpacity(0.4);
        // Quand le temps est écoulé, on redevient vulnérable
        if (compteur >= DUREE_MAX) {
            // On remet l'apparence d'origine
            vaisseau.setOpacity(1.0);

            vaisseau.setEtat(new EtatVulnerable(vaisseau));
        }
    }
}