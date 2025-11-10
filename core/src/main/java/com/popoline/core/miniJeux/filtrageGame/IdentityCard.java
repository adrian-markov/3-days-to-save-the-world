package com.popoline.core.miniJeux.filtrageGame;

import java.time.LocalDate;

public class IdentityCard {
    private String name;
    private String photo;
    private LocalDate expiraton;
    private LocalDate birthdate;

    public IdentityCard(String name, String photo, LocalDate expiraton, LocalDate birthdate) {
        this.name = name;
        this.photo = photo;
        this.expiraton = expiraton;
        this.birthdate = birthdate;
    }

    //Getters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhoto() {
        return photo;
    }

    public LocalDate getExpiraton() {
        return expiraton;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

}
