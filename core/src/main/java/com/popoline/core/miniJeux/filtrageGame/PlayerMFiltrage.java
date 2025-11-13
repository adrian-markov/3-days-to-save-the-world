package com.popoline.core.miniJeux.filtrageGame;

import java.util.List;

public class PlayerMFiltrage {
    private int passHumain;
    private int passAlien;
    private String message;
    private boolean interview = true;

    public void laisserPasser(Personnage personnage) {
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
        if (choix == 1) {
            message = "Donne ton nom";
            personnage.repondre();
        }
        if(choix == 2){
            message = "T'as quoi sur toi?";
            fouiller(personnage);
        }
        if(choix == 3){
            message = "Carte d'identity stp";
            personnage.getIdentityCard();
        }
        if(choix == 4){
            message = "Laisser passer";
            laisserPasser(personnage);
            interview = false;
        }
        if(choix == 5){
            message = "Accés refusé";
            interview = false;
        }
    }

    //Getters
    public int  getPassHumain() {
        return passHumain;
    }
    public int getPassAlien() {
        return passAlien;
    }

    public boolean isInterview() {
        return interview;
    }
}
