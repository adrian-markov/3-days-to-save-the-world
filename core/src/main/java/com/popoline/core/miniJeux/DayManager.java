package com.popoline.core.miniJeux;

import java.util.ArrayList;
import java.util.List;

public class DayManager {
    private static int day = 1;
    private List<Mission> missions;

    public DayManager() {
        missions = new ArrayList<>();
    }

    public void addMissions(List<Mission> mission) {
        this.missions.addAll(mission);
    }

    public void addOneMission(Mission mission) {
        this.missions.add(mission);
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
