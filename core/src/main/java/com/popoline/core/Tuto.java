package com.popoline.core;

public class Tuto {

    public enum DeskColor {
        BLUE, GREEN, YELLOW
    }

    private boolean missionCafeActive = false;
    private boolean missionCafeTerminee = false;

    private boolean missionBureauActive = false;
    private boolean missionBureauTerminee = false;

    private DeskColor deskColor = DeskColor.BLUE;
    private boolean deskHasPlant = false;

    public Tuto() {
    }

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
