package com.popoline.core.miniJeux.filtrageGame;

import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.MiniGameManager;
import com.popoline.globalGraphic.input.InputController;
import com.popoline.globalGraphic.render.miniJeux.LineChoiceRender;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FiltrageGame implements MiniGameManager {
    private ScoreSystem scoreSystem = new ScoreSystem();
    private List<Personnage> personnages = new ArrayList<>();
    private PlayerMFiltrage player;
    private boolean finishGame;
    private ChoixQuestion choixQuestion;
    private InputController input;
    private LineChoiceRender rectangle;
    private int positionChoix;
    private int numPerso = 0;

    public FiltrageGame(InputController input) {
        this.input = input;
        startGame();
    }

    public String scoreGagnant(){
        if (player.getPassAlien()>player.getPassHumain()){
            return "Alien";
        }
        else if (player.getPassAlien()<player.getPassHumain()){
            return "Humain";
        }
        else{
            return "Flemmard";
        }
    }

    @Override
    public void startGame() {
        player = new PlayerMFiltrage();
        choixQuestion = new ChoixQuestion();
        finishGame = false;
        personnages.add(new Personnage(
            "Jean Dupont",
            "Bonjour que me voulez vous ?",
            false,
            new IdentityCard("Jean Dupont", "photo_jean.png", LocalDate.of(2030, 5, 15), LocalDate.of(1995, 8, 21)),
            List.of(
                new Affaire("Carnet", "Un simple carnet avec des formules mathématiques dessus, c'est trop compliqué pour vous...", "carnet.png"),
                new Affaire("Pastilles", "C'est toujours bien d'avoir l'halaine fraiche", "pastilles.png")
            ))
        );
        personnages.add(new Personnage(
            "Marine Portier",
            "J'espère que ce ne sera pas long...",
            true,
            new IdentityCard("Marina Portiera", "photo_Marine.png", LocalDate.of(2027, 10, 1), LocalDate.of(1945, 1, 3)),
            List.of(
                new Affaire("Une clé USB", "Une clé USB ? Elle doit surement contenir pleins de secret", "cleUsb.png"),
                new Affaire("Creme", "Une creme pour les mains, pour les peaux sensibles j'imagine.", "creme.png")
            ))
        );
    }

    public void update() {
        if (!finishGame) {
            if(numPerso == personnages.size()){
                finishGame = true;
                endGame();
            }
            else {
                if (!player.isInterview()) {
                    numPerso += 1;
                    choixQuestion = new ChoixQuestion();
                    player.setInterview(true);
                }
                Personnage personnage = personnages.get(numPerso);
                choixQuestion.placerChoix(input.isLeftPressed(), input.isRightPressed());
                this.positionChoix = choixQuestion.getPosition();
                if (input.isEnterPressed()) {
                    player.interroger(personnage, choixQuestion.choisirOption());
                }
            }
        }
    }


    @Override
    public void endGame() {
        if (finishGame){
            scoreSystem.addScore(scoreGagnant(),30);
        }
    }

    public int getPositionChoix() {
        return positionChoix;
    }

    public boolean isFinishGame() {
        return finishGame;
    }
}
