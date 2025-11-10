package com.popoline.core.miniJeux.filtrageGame;

import java.util.List;

public class PlayerMFiltrage {
    private int passHumain;
    private int passAlien;
    private List<String> questions = List.of(
        "Nom",
        "Piece d'identité",
        "Fouiller",
        "Laisser passer",
        "Bloquer"
    );

    public void LaisserPasser(Personnage personnage) {
        if (personnage.isAlien()) {
            this.passAlien++;
        } else {
            this.passHumain++;
        }
    }

    public void fouiller(Personnage personnage) {
        for (Affaire affaire : personnage.getAffaires()) {
            System.out.println(affaire.getName());
        }
    }

    public void interroger(Personnage personnage, int choix) {
        System.out.println(questions.get(choix));
        personnage.repondre(choix);
    }

    //Getters
    public int  getPassHumain() {
        return passHumain;
    }
    public int getPassAlien() {
        return passAlien;
    }
}
