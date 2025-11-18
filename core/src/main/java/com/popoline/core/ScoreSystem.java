package com.popoline.core;

public class ScoreSystem {
    private static int scoreGentil = 0;
    private static int scoreMechant = 0;
    private static int scoreFlemmard = 0;

    public void addScore(String type, int points){
        if(type=="gentil"){
            scoreGentil+=points;
        }
        else if(type=="mechant"){
            scoreMechant+=points;
        }
        else if(type=="flemmard"){
            scoreFlemmard+=points;
        }
    }

    public int getScoreGentil() {
        return scoreGentil;
    }
    public int getScoreMechant() {
        return scoreMechant;
    }
    public int getScoreFlemmard() {
        return scoreFlemmard;
    }
}
