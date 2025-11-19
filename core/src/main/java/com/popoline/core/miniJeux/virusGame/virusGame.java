package com.popoline.core.miniJeux.virusGame;

import com.popoline.core.miniJeux.MiniGameManager;

import java.util.ArrayList;
import java.util.List;

public class virusGame implements MiniGameManager {
    private int nbBug;
    private PLayerVirusGame player;
    private List<Bug> bugs;
    private List<Amelioration> ameliorations;

    public virusGame() {
        player = new PLayerVirusGame();
        bugs = new ArrayList<Bug>();
        ameliorations = new ArrayList<Amelioration>();
        startGame();
    }
    public boolean gagner(){
        return true;
    }

    @Override
    public void startGame() {

    }

    @Override
    public void endGame() {
        if(nbBug==0){
            gagner();
        }
        if (player.getScoreBug() > 2000){
            gagner();
        };

    }

    private void createBug() {
        bugs.add(new Bug());
    }
    private void createAmelioration() {
    }
}
