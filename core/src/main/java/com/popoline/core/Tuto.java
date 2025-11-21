package com.popoline.core;

public class Tuto {

    public enum DeskColor {
        BLUE, GREEN, YELLOW
    }

    // Missions
    private boolean missionCafeActive = false;
    private boolean missionCafeTerminee = false;

    private boolean missionBureauActive = false;
    private boolean missionBureauTerminee = false;

    // Perso bureau
    private DeskColor deskColor = DeskColor.BLUE; // valeur par défaut
    private boolean deskHasPlant = false;         // valeur par défaut

    public Tuto() {
        // ⚠️ NE RIEN FAIRE D'AUTOMATIQUE ICI
        // pas de random, pas de mission terminée d'office
    }

    // === Missions café ===
    public boolean isMissionCafeActive()      { return missionCafeActive; }
    public boolean isMissionCafeTerminee()   { return missionCafeTerminee; }

    public void setMissionCafeActive(boolean active) {
        this.missionCafeActive = active;
    }

    public void setMissionCafeTerminee(boolean terminee) {
        this.missionCafeTerminee = terminee;
        if (terminee) {
            this.missionCafeActive = false;
        }
    }

    // === Missions bureau ===
    public boolean isMissionBureauActive()     { return missionBureauActive; }
    public boolean isMissionBureauTerminee()   { return missionBureauTerminee; }

    public void setMissionBureauActive(boolean active) {
        this.missionBureauActive = active;
    }

    public void setMissionBureauTerminee(boolean terminee) {
        this.missionBureauTerminee = terminee;
        if (terminee) {
            this.missionBureauActive = false;
        }
    }

    // === Perso bureau ===
    public DeskColor getDeskColor() {
        return deskColor;
    }

    public void setDeskColor(DeskColor deskColor) {
        if (deskColor != null) {
            this.deskColor = deskColor;
        }
    }

    public boolean isDeskHasPlant() {
        return deskHasPlant;
    }

    public void setDeskHasPlant(boolean deskHasPlant) {
        this.deskHasPlant = deskHasPlant;
    }
}
