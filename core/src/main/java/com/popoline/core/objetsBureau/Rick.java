package com.popoline.core.objetsBureau;

import com.popoline.core.Office;
import com.popoline.core.Tuto;

public class Rick extends InteractiveObject {

    public Rick(float x, float y) {
        super(x, y);
        this.message = "Yo, c'est Rick.";
    }

    @Override
    public void interaction(Office world) {

        Tuto tuto = world.getTuto();

        boolean cafeActive   = tuto.isMissionCafeActive();
        boolean cafeDone     = tuto.isMissionCafeTerminee();
        boolean bureauActif  = tuto.isMissionBureauActive();
        boolean bureauDone   = tuto.isMissionBureauTerminee();

        // 1) Aucune mission du café encore donnée
        if (!cafeActive && !cafeDone) {
            tuto.setMissionCafeActive(true);
            world.startInteraction(
                "Yo, j'ai une mission pour toi : va prendre un café à la machine, puis reviens me voir."
            );
            return;
        }

        // 2) Mission café en cours
        if (cafeActive && !cafeDone) {
            world.startInteraction("Toujours pas de café ? Va voir la machine à café, elle t'attend.");
            return;
        }

        // 3) Café terminé, mission bureau pas encore donnée
        if (cafeDone && !bureauActif && !bureauDone) {
            tuto.setMissionBureauActive(true);
            world.startInteraction(
                "Nice, merci pour le café ! Maintenant, va à ton bureau et personnalise-le un peu. " +
                    "Ajoute ta touche perso."
            );
            return;
        }

        // 4) Mission bureau en cours
        if (bureauActif && !bureauDone) {
            world.startInteraction("Alors, ton bureau ? Il a toujours l'air tout triste. Va le personnaliser !");
            return;
        }

        // 5) Toutes les missions finies
        if (bureauDone) {
            world.startInteraction("Ton café est bu, ton bureau est stylé. T'es officiellement opérationnel.");
            return;
        }

        // fallback
        world.startInteraction(message);
    }
}


