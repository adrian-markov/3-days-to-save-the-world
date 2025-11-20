package com.popoline.core.miniJeux.virusGame;

import java.util.Random;

public class Bug {
    private float posX;
    private float posY;
    private boolean isClear;
    private static int valeur;
    private static float vitesseAffichage;
    private Random rand;
    static {
        valeur = 1;
        vitesseAffichage = 200;
    }
    public Bug(float widthScreen, float heighScreen) {
        rand = new Random();
        posX = rand.nextFloat() * widthScreen;
        posY = rand.nextFloat() * heighScreen;
    }

    public void isClicked(){
        isClear = true;
    }
    public float getPosX() {
        return posX;
    }

    public float getPosY() {
        return posY;
    }

    public boolean isClear() {
        return isClear;
    }
    public static void setValeur(int valeur) {
        Bug.valeur = valeur;
    }

    public static float getVitesseAffichage() {
        return vitesseAffichage;
    }

    public static void setVitesseAffichage(float vitesseAffichage) {
        Bug.vitesseAffichage = vitesseAffichage;
    }

    public static int getValeur() {
        return valeur;
    }
}
