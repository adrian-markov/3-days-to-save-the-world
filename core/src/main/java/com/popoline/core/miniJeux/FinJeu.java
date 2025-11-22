package com.popoline.core.miniJeux;

import com.popoline.core.ScoreSystem;

public class FinJeu {
    private boolean quitter;
    private Mission mission;
    private ScoreSystem scoreSystem;
    private String type;
    private int points;
    private boolean affecterPoint = false;
    private int ptBaseGentil;
    private int ptBaseMechant;
    private int ptBaseFlemmard;

    public FinJeu(Mission mission, ScoreSystem scoreSystem) {
        this.quitter = false;
        this.mission = mission;
        this.scoreSystem = scoreSystem;
        this.ptBaseFlemmard = scoreSystem.getScoreFlemmard();
        this.ptBaseMechant = scoreSystem.getScoreMechant();
        this.ptBaseGentil = scoreSystem.getScoreGentil();
    }

    public void affecterPoint(String type, int points){
        this.type = type;
        this.points = points;
        if(type=="gentil") {
            if (scoreSystem.getScoreGentil() == ptBaseGentil){
                scoreSystem.addScore(type, points);
            }
        }
        if(type=="mechant"){
            if (scoreSystem.getScoreMechant() == ptBaseMechant){
                scoreSystem.addScore(type, points);
            }
        }
        if(type=="flemmard") {
            if (scoreSystem.getScoreFlemmard() == ptBaseFlemmard) {
                scoreSystem.addScore(type, points);
            }
        }

        System.out.println(scoreSystem.getScoreFlemmard());
        System.out.println(scoreSystem.getScoreMechant());
        System.out.println(scoreSystem.getScoreGentil());
    }

    public void retourMenu(boolean isSpacePressed){
        if (isSpacePressed){
            this.quitter = true;
        }
    }

    public Mission getMission() {
        return mission;
    }
    public boolean isQuitter() {
        return quitter;
    }

    public int getPoints() {
        return points;
    }

    public String getType() {
        return type;
    }
}
