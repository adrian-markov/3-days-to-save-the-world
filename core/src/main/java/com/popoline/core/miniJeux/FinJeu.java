package com.popoline.core.miniJeux;

import com.popoline.core.ScoreSystem;

public class FinJeu {
    private boolean quitter;
    private Mission mission;
    private ScoreSystem scoreSystem;
    private String type;
    private int points;

    public FinJeu(Mission mission, ScoreSystem scoreSystem) {
        this.quitter = false;
        this.mission = mission;
        this.scoreSystem = scoreSystem;
    }

    public void affecterPoint(String type, int points){
        this.type = type;
        this.points = points;
        scoreSystem.addScore(type, points);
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
