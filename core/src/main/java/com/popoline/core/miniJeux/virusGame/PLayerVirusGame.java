package com.popoline.core.miniJeux.virusGame;

import java.util.List;
import java.util.Random;

public class PLayerVirusGame {
    private float posX;
    private float posY;
    private Random rand;

    private int scoreBug;

    public void clique(Bug bug){
        bug.isClicked();
        this.scoreBug += Bug.getValeur();
    }

    public List<Bug> acheterAmelioration(Amelioration amelioration, VirusGame virusGame , float widthScreen, float heighScreen){
        if (!amelioration.isBought() && this.scoreBug >= amelioration.getCout()) {
            this.scoreBug -= amelioration.getCout();
            Bug.setValeur(Bug.getValeur() + amelioration.getBenusValeur());
            Bug.setVitesseAffichage(Bug.getVitesseAffichage() + amelioration.getBonusVitesse());
            amelioration.setIsBought(true);
            if(amelioration.getajoutBug()>0){
                rand = new Random();
                posX = rand.nextFloat() * widthScreen;
                posY = rand.nextFloat() * heighScreen;
                virusGame.addNbBug(amelioration.getajoutBug());
                return virusGame.updateCreationBug(amelioration.getajoutBug(), widthScreen, heighScreen);
            }
            System.out.println(Bug.getValeur());
            System.out.println(amelioration.getBenusValeur());
        return null;
        }
        return null;
    }

    public int getScoreBug() {
        return scoreBug;
    }
}
