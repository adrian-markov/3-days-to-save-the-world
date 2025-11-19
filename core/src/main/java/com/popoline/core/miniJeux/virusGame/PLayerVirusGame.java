package com.popoline.core.miniJeux.virusGame;

public class PLayerVirusGame {
    private int scoreBug;

    public void clique(Bug bug){
        bug.isClear();
        this.scoreBug += bug.getValeur();
    }

    public void acheterAmelioration(Amelioration amelioration){
        if (!amelioration.isBought() && this.scoreBug >= amelioration.getCout()) {
            this.scoreBug -= amelioration.getCout();
            Bug.setValeur(Bug.getValeur() + amelioration.getBenusValeur());
            Bug.setVitesseAffichage(Bug.getVitesseAffichage() + amelioration.getBonusVitesse());
            amelioration.setIsBought(true);
        }
    }

    public int getScoreBug() {
        return scoreBug;
    }
}
