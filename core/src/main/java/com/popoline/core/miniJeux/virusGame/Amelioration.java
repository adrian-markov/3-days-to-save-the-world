package com.popoline.core.miniJeux.virusGame;

public class Amelioration {
    private String titre;
    private String description;
    private float bonusVitesse;
    private int benusValeur;
    private boolean isBought;
    private int cout;
    private int ajoutBug;

    public  Amelioration(String titre, String description, float bonusVitesse, int benusValeur, int ajoutBug, int cout)
    {
        this.titre=titre;
        this.description=description;
        this.bonusVitesse=bonusVitesse;
        this.benusValeur=benusValeur;
        this.cout=cout;
        this.isBought=false;
        this.ajoutBug=ajoutBug;
    }

    //Getters
    public String getTitre() {
        return titre;
    }
    public String getDescription() {
        return description;
    }
    public float getBonusVitesse() {
        return bonusVitesse;
    }
    public int getBenusValeur() {
        return benusValeur;
    }
    public boolean isBought() {
        return isBought;
    }
    public int getCout() {
        return cout;
    }
    public int getajoutBug() {
        return ajoutBug;
    }

    //Setters

    public void setIsBought(boolean isBought) {
        this.isBought=isBought;
    }




}
