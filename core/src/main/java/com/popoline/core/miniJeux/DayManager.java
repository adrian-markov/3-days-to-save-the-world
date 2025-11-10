package com.popoline.core.miniJeux;

import java.util.ArrayList;
import java.util.List;

public class DayManager {
    private static int day = 1;
    private List<Mission> missions;

    public DayManager() {
        this.missions = new ArrayList<>();
    }

    public void addMission(List<Mission> mission) {
        this.missions.addAll(mission);
    }

    public List<Mission> getMissions() {
        return missions;
    }
    public int getDay() {
        return day;
    }

    public void passDay() {
        this.day += 1;
    }

    public void crashDayMission(){
        this.missions.clear();
    }
}
