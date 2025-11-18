package com.popoline.core.objetsBureau;

import com.popoline.core.Office;
import com.popoline.core.Tuto;

public class CoffeeMachine extends InteractiveObject {

    public CoffeeMachine(float x, float y) {
        super(x, y);
        this.message = "Une machine à café toute simple.";
    }

    @Override
    public void interaction(Office world) {

        Tuto tuto = world.getTuto();

        // Mission café en cours, pas encore validée
        if (tuto.isMissionCafeActive() && !tuto.isMissionCafeTerminee()) {
            tuto.setMissionCafeTerminee(true);
            world.startInteraction("Tu prends un bon café bien chaud. Retourne voir Rick !");
            return;
        }

        // Mission café déjà terminée
        if (tuto.isMissionCafeTerminee()) {
            world.startInteraction("Tu as déjà ton café, ça suffit pour l'instant.");
            return;
        }

        // Pas de mission liée au café
        world.startInteraction(message);
    }
}


