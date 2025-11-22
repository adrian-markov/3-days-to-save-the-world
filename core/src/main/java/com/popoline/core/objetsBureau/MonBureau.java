package com.popoline.core.objetsBureau;

import com.popoline.core.Office;
import com.popoline.core.Tuto;

public class MonBureau extends InteractiveObject {

    public MonBureau(float x, float y) {
        super(x, y);
    }

    @Override
    public void interaction(Office world) {
        Tuto tuto = world.getTuto();

        if (tuto.isMissionBureauActive() && !tuto.isMissionBureauTerminee()) {

            world.startDeskCustomization();

            world.startInteraction(
                "Choisis ton bureau : 1=Bleu, 2=Vert, 3=Jaune, P=Plante ON/OFF, Entrée pour valider."
            );
            return;
        }

        world.startInteraction(message);
    }
}
