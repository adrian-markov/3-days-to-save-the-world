package com.popoline.core.miniJeux;

import java.util.ArrayList;
import java.util.List;

public class DayManager {
    private static int day = 1;
    private List<Mission> missions;

    public DayManager() {
        missions = List.of(
            new Mission("Parle a Rick",
                "Tu es nouveau dans l'entreprise, \n" +
                    "tu as besoin de d'aide !",
                1),
            new Mission("Qui est qui?",
                "Direction ton ordinateur, une liste \n" +
                    "de carte d'alien a ete melange ! \n" +
                    "Range les!",
                2),
            new Mission("Les aliens à nos portes",
                "Va à l'entree, tu dois trier les \n" +
                    "arrivants.",
                3),
            new Mission("Un enorme Virus",
                "Des virus ont envahi les serveurs de \n" +
                    "l'entreprise, va regler ca.",
                3)
        );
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
