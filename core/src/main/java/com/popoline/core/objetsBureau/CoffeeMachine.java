package com.popoline.core.objetsBureau;

import com.popoline.core.Office;

public class CoffeeMachine extends InteractiveObject {

    public CoffeeMachine(float x, float y) {
        super(x, y);
        this.message = "Une machine à café toute simple.";
    }

    @Override
    public void interaction(Office world) {
        if (world.isMissionCafeActive() && !world.isMissionCafeTerminee()) {

            world.setMissionCafeTerminee(true);
            world.startInteraction("Tu prends un bon café bien chaud. Retourne voir Rick !");
        }

        else if (world.isMissionCafeTerminee()) {
            world.startInteraction("Tu as déjà ton café, pas besoin d'en reprendre tout de suite.");
        }
        // Aucune mission en cours :
        else {
            world.startInteraction(message); // "Une machine à café toute simple."
        }
    }
}

