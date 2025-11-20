package com.popoline.core;


public class Tuto {


    private boolean missionCafeActive = false;
    private boolean missionCafeTerminee = false;


    private boolean missionBureauActive = false;
    private boolean missionBureauTerminee = false;



    public boolean isMissionCafeActive() {
        return missionCafeActive;
    }

    public void setMissionCafeActive(boolean missionCafeActive) {
        this.missionCafeActive = missionCafeActive;
    }

    public boolean isMissionCafeTerminee() {
        return missionCafeTerminee;
    }

    public void setMissionCafeTerminee(boolean missionCafeTerminee) {
        this.missionCafeTerminee = missionCafeTerminee;
    }



    public boolean isMissionBureauActive() {
        return missionBureauActive;
    }

    public void setMissionBureauActive(boolean missionBureauActive) {
        this.missionBureauActive = missionBureauActive;
    }

    public boolean isMissionBureauTerminee() {
        return missionBureauTerminee;
    }

    public void setMissionBureauTerminee(boolean missionBureauTerminee) {
        this.missionBureauTerminee = missionBureauTerminee;
    }
}
