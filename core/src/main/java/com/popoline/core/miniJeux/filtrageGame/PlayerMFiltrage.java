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
        personnage.setAcceted(true);
    }

    public void fouiller(Personnage personnage) {
        for (Affaire affaire : personnage.getAffaires()) {
            System.out.println(affaire.getName());
            System.out.println(affaire.getDescription());
        }
    }

    public void interroger(Personnage personnage, int choix) {
        if (choix == 1) {
            personnage.repondre();
        }
        if(choix == 2){
            System.out.println(personnage.getIdentityCard().getName());
            System.out.println(personnage.getIdentityCard().getBirthdate());
            System.out.println(personnage.getIdentityCard().getExpiraton());
        }
        if(choix == 3){
            fouiller(personnage);
        }
        if(choix == 4){
            laisserPasser(personnage);
            interview = false;
        }
        if(choix == 5){
            interview = false;
            personnage.setAcceted(false);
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

    public void setInterview(boolean interview) {
        this.interview = interview;
    }
}
