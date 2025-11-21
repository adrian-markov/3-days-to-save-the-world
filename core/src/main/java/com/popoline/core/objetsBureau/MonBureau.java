package com.popoline.core.objetsBureau;

import com.popoline.core.Office;
import com.popoline.core.Tuto;

public class MonBureau extends InteractiveObject {

    public MonBureau(float x, float y) {
        super(x, y);
        this.message = "Voici mon bureau.";
    }

    @Override
    public void interaction(Office world) {
        Tuto tuto = world.getTuto();

        // Si la mission bureau est active et pas terminée → on lance la personnalisation
        if (tuto.isMissionBureauActive() && !tuto.isMissionBureauTerminee()) {

            world.startDeskCustomization(); // ⭐ on active le mode menu dans Office

            world.startInteraction(
                "Choisis ton bureau : 1=Bleu, 2=Vert, 3=Jaune, P=Plante ON/OFF, Entrée pour valider."
            );
            return;
        }

        // Si la mission bureau est déjà terminée
        if (tuto.isMissionBureauTerminee()) {
            world.startInteraction("Ton bureau est déjà personnalisé. Stylé.");
            return;
        }

        // Sinon comportement par défaut
        world.startInteraction(message);
    }
}
