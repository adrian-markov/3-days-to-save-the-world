package com.popoline.core.miniJeux.virusGame;

import com.popoline.core.miniJeux.MiniGameManager;
import com.popoline.gdx.render.miniJeux.virusGame.GdxVirusRender;

import java.util.ArrayList;
import java.util.List;

public class VirusGame implements MiniGameManager {
    private int nbBug;
    private PLayerVirusGame player;
    private List<Bug> bugs;
    private List<Amelioration> ameliorations;
    private List<GdxVirusRender> virusList ;

    public VirusGame() {
        player = new PLayerVirusGame();
        bugs = new ArrayList<Bug>();
        ameliorations = new ArrayList<Amelioration>();
        virusList = new ArrayList<>();
        nbBug = 30;
        createAmelioration();
    }
    public boolean gagner(){
        return true;
    }

    @Override
    public void startGame() {
        if(nbBug==0){
            endGame();
        }
        if (player.getScoreBug() > 2000){
            endGame();
        };
    }

    @Override
    public void endGame() {
        gagner();
    }

    public void createBug(float widthScreen, float heighScreen) {
        for (int i = 0; i < nbBug; i++) {
            bugs.add(new Bug(widthScreen, heighScreen));
        }
    }

    public List<Bug> updateCreationBug(int newNbBug, float widthScreen, float heighScreen){
        List<Bug> newBugs = new ArrayList<>();
        for (int i = 0; i < newNbBug; i++) {
            Bug bug = new Bug(widthScreen, heighScreen);
            bugs.add(bug);
            newBugs.add(bug);
        }
        return newBugs;
    }
    public void createAmelioration() {
        ameliorations.addAll(
            List.of(
             new Amelioration("Un truc en plus", "valeur bug + 20 & + 50 bugs",0, 20,50,25),
             new Amelioration("Encore plus de virus", "+200 bugs", 0,0,200,300),
             new Amelioration("De la vitesse !", "vitesse apparition + 100ms", 100,0,0, 60),
             new Amelioration("Toujours plus de bug !", "valeur bugs + 20 & +300 bugs",0,0,300,600), new Amelioration("On va tout casser", "vitesse apparition + 200ms & + 500 bugs", 200,0,500,1000)
            )
        );
    }

    //Getters

    public List<Amelioration> getAmeliorations() {
        return ameliorations;
    }

    public  PLayerVirusGame getPlayer() {
        return player;
    }

    public List<Bug> getBugs() {
        return bugs;
    }
    public void removeVirus() {
        if(nbBug>0){
            this.nbBug -=1;
        }
    }
    public int getNbBug() {
        return nbBug;
    }

    public void addNbBug(int nbBug) {
        this.nbBug += nbBug;
    }
}
