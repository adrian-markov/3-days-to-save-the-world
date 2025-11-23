package com.popoline.core.miniJeux.virusGame;

import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.FinJeu;
import com.popoline.core.miniJeux.Introduction;
import com.popoline.core.miniJeux.MiniGameManager;
import com.popoline.core.miniJeux.Mission;
import com.popoline.gdx.render.miniJeux.virusGame.GdxVirusRender;

import java.util.ArrayList;
import java.util.List;

public class VirusGame implements MiniGameManager {
    private int nbBug;
    private PLayerVirusGame player;
    private List<Bug> bugs;
    private List<Amelioration> ameliorations;
    private List<GdxVirusRender> virusList ;
    private boolean running;
    private Introduction  introduction;
    private FinJeu finJeu;
    private ScoreSystem scoreSystem;

    public VirusGame(ScoreSystem scoreSystem) {
        this.scoreSystem = scoreSystem;
        player = new PLayerVirusGame();
        bugs = new ArrayList<Bug>();
        ameliorations = new ArrayList<Amelioration>();
        virusList = new ArrayList<>();
        nbBug = 60;
        createAmelioration();
        introduction = new Introduction(
            "Virus Game",
            "Vous devrez cliquer sur les virus en utilisant \n" +
                "stratégiquement les différentes améliorations.\n" +
                "Si vous réussisez à éliminé tous les bugs,\n"+
                "les militaires \"pourront continuer leur opérations\n"+
                "Par contre si le score de bug arrive à 2000, les\n" +
                " servers seront détruit et les aliens pourront \n" +
                "continuer leur invations\n" +
                "\n" +
                "Appuyer sur ESPACE pour jouer\n" +
                "Appuyer sur ECHAP pour quitter",
            null
        );

        finJeu = new FinJeu(null, scoreSystem);

    }

    @Override
    public void startGame() {
        running = true;
        endGame();
    }

    @Override
    public void endGame() {
        if(nbBug==0){
            finJeu.affecterPoint("gentil", 30);
            running = false;
        } else if (player.getScoreBug()>2000) {
            finJeu.affecterPoint("mechant", 30);
            running = false;
        }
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
                new Amelioration("De la vitesse !", "vitesse apparition X2", 2F,0,0, 60),
                new Amelioration("Toujours plus de bug !", "valeur bugs + 20 & +300 bugs",0,0,300,600),
                new Amelioration("On va tout casser", "valeur bugs +50 & + 500 bugs", 0,50,500,1000)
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

    public boolean isRunning() {
        return running;
    }

    public Introduction getIntroduction() {
        return introduction;
    }

    public FinJeu getFinJeu() {
        return finJeu;
    }
}
