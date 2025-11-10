package com.popoline.core.miniJeux.filtrageGame;

public class Affaire {
    private String name;
    private String description;
    private String image;

    public  Affaire(String name, String description, String image) {
        this.name = name;
        this.description = description;
        this.image = image;
    }
    public String getName() {
        return this.name;
    }
    public String getDescription() {
        return this.description;
    }
    public String getImage() {
        return this.image;
    }
}
