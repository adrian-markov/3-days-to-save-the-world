package com.popoline.core.miniJeux;

public class Mission {
    private String missionName;
    private String missionDescription;
    private boolean done;
    private int day;

    public Mission(String missionName, String missionDescription, int day) {
        this.missionName = missionName;
        this.missionDescription = missionDescription;
        this.day = day;
    }

    public String getMissionName() {
        return missionName;
    }
    public String getMissionDescription() {
        return missionDescription;
    }
    public boolean isDone() {
        return done;
    }
    public void setDone(boolean done) {
        this.done = done;
    }
    public int getDay() {
        return day;
    }
}
