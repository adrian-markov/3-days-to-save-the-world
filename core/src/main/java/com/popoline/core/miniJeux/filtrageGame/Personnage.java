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

    public Personnage(String name, String phrase, boolean isAlien, IdentityCard identityCard, List<Affaire> affaires) {
        this.name = name;
        this.phrase = phrase;
        this.isAlien = isAlien;
        this.identityCard = identityCard;
        this.affaires = affaires;
        this.isAcceted = false;
    }

    public void repondre(){
        System.out.println("Je suis "+this.name+". "+this.phrase);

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
}
