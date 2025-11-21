package com.popoline.core.miniJeux;

import com.popoline.globalGraphic.input.InputController;

public class Introduction {
    private String gameName;
    private String gameRules;
    private boolean startGame;
    private boolean quitter;
    private Mission mission;


    public Introduction(String gameName, String gameRules, Mission mission) {
        this.gameName = gameName;
        this.gameRules = gameRules;
        this.mission = mission;
        this.startGame = false;
        this.quitter = false;
    }

    public void commencer(boolean isSpacePressed, boolean isEchapPressed){
        if (isSpacePressed){
            startGame = true;
        }else if (isEchapPressed){
            quitter = true;
        }
    }

    public  String getGameName() {
        return gameName;
    }
    public String getGameRules() {
        return gameRules;
    }

    public Mission getMission() {
        return mission;
    }

    public boolean isStartGame() {
        return startGame;
    }
    public boolean isQuitter() {
        return quitter;
    }
}
