package com.popoline.core.miniJeux;

import com.popoline.core.ScoreSystem;

import java.util.ArrayList;
import java.util.List;

public class DayManager {
    private static int day =1;
    private List<Mission> missions;
    private ScoreSystem scoreSystem;
    public DayManager(ScoreSystem scoreSystem) {
        this.scoreSystem = scoreSystem;
        missions = new ArrayList<>();
        missions.add(new Mission("Parle a Rick",
            "Tu es nouveau dans l'entreprise,\n" +
                "tu as besoin de d'aide !\n" +
                "ps : Il a les cheveux bleus",
            1));
        missions.add(new Mission("Qui est qui?",
            "Direction ton ordinateur \n" +
                "Des cartes on été melangé!\n"+
                "appuie sur 3 et au boulot !",
            2));
        missions.add(new Mission("Flemmard et fier de l'être!",
            "Direction ton ordinateur\n" +
                "appuie sur 4 et amuse-toi !",
            2));
        missions.add(new Mission("Les aliens à nos portes",
            "Va à l'entree, tu dois trier les \n" +
                "arrivants.\n" +
                "Interagie avec les tables de l'entree",
            3));
        missions.add(new Mission("Un enorme Virus",
            "Des virus ont envahi les serveurs de \n" +
                "l'entreprise, va regler ça. Sinon tu \n" +
                "peux aussi aller jouer à Snake...\n" +
                "Direction ton ordinateur appuie sur 5",
            3));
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
