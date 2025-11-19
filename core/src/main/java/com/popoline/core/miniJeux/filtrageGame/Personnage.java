package com.popoline.core.miniJeux.filtrageGame;

import java.util.List;

public class Personnage {
    private List<String> reponses;
    private String name;
    private String phrase;
    private boolean isAlien;
    private IdentityCard identityCard;
    private List<Affaire> affaires;
    private boolean isAcceted;
    private String image;

    public Personnage(String name, String image, String phrase, boolean isAlien, IdentityCard identityCard, List<Affaire> affaires) {
        this.name = name;
        this.image = image;
        this.phrase = phrase;
        this.isAlien = isAlien;
        this.identityCard = identityCard;
        this.affaires = affaires;
        this.isAcceted = false;
    }

    public void repondre(){
        this.phrase = "Je suis "+this.name+". \n"+this.phrase;

    }

    //Getters
    public List<String> getReponses() {
        return this.reponses;
    }
    public String getName() {
        return this.name;
    }
    public  String getPhrase() {
        return this.phrase;
    }
    public boolean isAlien() {
        return this.isAlien;
    }
    public IdentityCard getIdentityCard() {
        return this.identityCard;
    }
    public List<Affaire> getAffaires() {
        return this.affaires;
    }
    public boolean isAcceted() {
        return this.isAcceted;
    }
    public void setAcceted(boolean isAcceted) {
        this.isAcceted = isAcceted;
    }
    public String getImage() {
        return this.image;
    }
}
