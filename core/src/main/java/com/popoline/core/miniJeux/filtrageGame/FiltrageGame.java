package com.popoline.core.miniJeux.filtrageGame;

import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.FinJeu;
import com.popoline.core.miniJeux.Introduction;
import com.popoline.core.miniJeux.MiniGameManager;
import com.popoline.globalGraphic.input.InputController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FiltrageGame implements MiniGameManager {
    private ScoreSystem scoreSystem;
    private List<Personnage> personnages = new ArrayList<>();
    private PlayerMFiltrage player;
    private boolean finishGame;
    private ChoixQuestion choixQuestion;
    private InputController input;
    private int positionChoix;
    private int numPerso = 0;
    private boolean selected;
    private boolean isFouiller = false;
    private boolean isQuestioning = false;
    private boolean isLookingId = false;
    private String currentResponce;
    private Introduction introduction;
    private FinJeu finJeu;
    public FiltrageGame(InputController input, ScoreSystem scoreSystem) {
        this.input = input;
        this.scoreSystem = scoreSystem;

        introduction = new Introduction(
            "Filtrage Game",
            "Une serie de personnes vont passer \n" +
                "devant vous et vous devrez choisir si \n" +
                " ils sont humains ou aliens, et les laissez\n" +
                "passer en fonction\n"+
                "Utiliser les fleches pour choisir une option\n" +
                "Utiliser l'ANTI-SPACE pour retourner en arrière\n" +
                "et la touche ENTREE pour selectionner\n"+
                "ps : Les aliens sont peut être pas si \n" +
                "mechant...\n"+
                "Appuyer sur ESPACE pour jouer\n" +
                "Appuyer sur ECHAP pour quitter",
            null
        );
        startGame();
        finJeu = new FinJeu(null, scoreSystem);

    }

    public String scoreGagnant(){
        if (player.getPassAlien()>player.getPassHumain()){
            return "mechant";
        }
        else if (player.getPassAlien()<player.getPassHumain()){
            return "gentil";
        }
        else{
            return "flemmard";
        }
    }

    @Override
    public void startGame() {
        player = new PlayerMFiltrage();
        choixQuestion = new ChoixQuestion();
        creationPersonnages();
        finishGame = false;
        selected = false;
    }

    @Override
    public void endGame() {
        if (finishGame){
            finJeu.affecterPoint(scoreGagnant(), 30);
        }
    }



    public void update() {
        if (!finishGame) {
            if(numPerso == personnages.size()){
                finishGame = true;
                endGame();
            }
            else {
                Personnage personnage = personnages.get(numPerso);
                currentResponce = personnage.getPhrase();
                if (!player.isInterview()) {
                    choixQuestion = new ChoixQuestion();
                    player.setInterview(true);
                    numPerso += 1;
                }else {
                    choixQuestion.placerChoix(input.isLeftPressed(), input.isRightPressed());
                    this.positionChoix = choixQuestion.getPosition();
                    if (input.isEnterPressed() && !isFouiller) {
                        player.interroger(personnage, choixQuestion.choisirOption());
                        int choix = choixQuestion.choisirOption();
                        selected = true;
                        if (choix == 3) {
                            isFouiller = true;
                        }
                        if (choix == 1){
                            isQuestioning = true;
                        }
                        if(choix == 2){
                            isLookingId = true;
                        }
                    }
                    if (input.isBackSpacePressed()) {
                        isFouiller = false;
                        isQuestioning = false;
                        isLookingId = false;
                    }
                }
            }
        }
    }




    public void creationPersonnages() {
        personnages.add(new Personnage(
            "Jean Dupont",
            "filtrageGame/personnages/perso4.png",
            "Bonjour que me voulez vous ?",
            false,
            new IdentityCard("Jean Dupont", "filtrageGame/personnageCarteId/perso4.png", LocalDate.of(2030, 5, 15), LocalDate.of(1995, 8, 21)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Carnet", "Un simple carnet avec des formules mathématiques dessus, c'est trop compliqué pour vous...", "filtrageGame/objets/carnet.png"),
                new Affaire("Pastilles", "C'est toujours bien d'avoir l'haleine fraîche", "filtrageGame/objets/pastille.png")
            ))
        ));

        personnages.add(new Personnage(
            "Marine Portier",
            "filtrageGame/personnages/perso3.png",
            "J'espère que ce ne sera pas long...",
            true,
            new IdentityCard("Marina Portiera", "filtrageGame/personnageCarteId/perso3.png", LocalDate.of(2027, 10, 1), LocalDate.of(1945, 1, 3)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Clé USB", "Une clé USB ? Elle doit sûrement contenir plein de secrets.", "filtrageGame/objets/cleUsb.png")
            ))
        ));

        personnages.add(new Personnage(
            "Bernard Frite",
            "filtrageGame/personnages/perso1.png",
            "Oh mince, j’ai encore perdu mon tournevis dans la friteuse...",
            false,
            new IdentityCard("Bernard Frite", "filtrageGame/personnageCarteId/perso1.png", LocalDate.of(2033, 8, 22), LocalDate.of(1972, 3, 19)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Tournevis", "Toujours utile, même pour les frites apparemment.", "filtrageGame/objets/tournevis.png"),
                new Affaire("Ticket de fast-food", "Daté de 2012. Il le garde 'au cas où'.", "filtrageGame/objets/ticket.png")
            ))
        ));

        personnages.add(new Personnage(
            "Alain Lumix",
            "filtrageGame/personnages/perso2.png",
            "Bonjour, je suis humain. J’adore manger... euh... des spaghettis, oui, humains aussi.",
            true,
            new IdentityCard("Alan Lumix", "filtrageGame/personnageCarteId/perso2.png", LocalDate.of(2031, 4, 10), LocalDate.of(1994, 6, 30)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Fourchette électrique", "Elle vibre et émet de la lumière bleue. Très discret.", "filtrageGame/objets/pastille.png"),
                new Affaire("Boîte de piles", "Il dit que c’est son 'en-cas préféré'.", "filtrageGame/objets/pastille.png"),
                new Affaire("Lunettes à vision thermique", "Il prétend que c’est pour 'mieux lire dans le noir'.", "filtrageGame/objets/pastille.png")
            ))
        ));

        personnages.add(new Personnage(
            "Clara Tidy",
            "filtrageGame/personnages/perso2.png",
            "Un bureau bien rangé, c’est un esprit bien rangé. Le vôtre a l’air... désordonné.",
            false,
            new IdentityCard("Clara Tidy", "filtrageGame/personnageCarteId/perso2.png", LocalDate.of(2032, 12, 1), LocalDate.of(1990, 7, 2)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Lingette désinfectante", "Elle en a un paquet pour chaque poche.", "filtrageGame/objets/pastille.png"),
                new Affaire("Marqueur", "Chaque objet est étiqueté, même ses étiquettes.", "filtrageGame/objets/pastille.png"),
                new Affaire("Chronomètre", "Elle mesure combien de temps vous mettez à respirer.", "filtrageGame/objets/pastille.png")
            ))
        ));

        personnages.add(new Personnage(
            "Gérard Pluton",
            "filtrageGame/personnages/perso2.png",
            "Oui oui, j’aime les trucs humains comme... les chaises et... les fromages.",
            true,
            new IdentityCard("Gerard Plouton", "filtrageGame/personnageCarteId/perso2.png", LocalDate.of(2035, 9, 9), LocalDate.of(1988, 1, 5)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Guide touristique de la Terre", "Très utilisé, avec des passages sur 'comment saluer un humain'.", "filtrageGame/objets/pastille.png"),
                new Affaire("Télécommande", "Un seul bouton, marqué 'Retour'.", "filtrageGame/objets/pastille.png"),
                new Affaire("Bracelet lumineux", "Il dit que c’est un bijou traditionnel... de Bretagne. Lumineuse, la Bretagne.", "filtrageGame/objets/pastille.png"),
                new Affaire("Carte galactique", "Repliée dans un vieux ticket de métro. Très discret.", "filtrageGame/objets/pastille.png")
            ))
        ));

        personnages.add(new Personnage(
            "Nadia Verton",
            "filtrageGame/personnages/perso2.png",
            "Moi ? Une humaine. J’adore boire de l’eau et... dormir, parfois.",
            true,
            new IdentityCard("Nadia Vertonne", "filtrageGame/personnageCarteId/perso2.png", LocalDate.of(2030, 11, 11), LocalDate.of(1995, 3, 22)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Boîte d’air comprimé", "Elle dit que c’est son 'snack préféré'.", "filtrageGame/objets/pastille.png"),
                new Affaire("Gants en argent", "Elle prétend que c’est pour éviter les microbes... ou les radiations.", "filtrageGame/objets/pastille.png"),
                new Affaire("Petit globe terrestre", "Elle s’en sert comme boussole. Mauvaise idée.", "filtrageGame/objets/pastille.png"),
                new Affaire("Manuel 'Comment se comporter comme un humain'", "Chapitre 1 : Cligner des yeux. Elle prend des notes.", "filtrageGame/objets/pastille.png")
            ))
        ));

        personnages.add(new Personnage(
            "Kevin Stardust",
            "filtrageGame/personnages/perso2.png",
            "La Terre n’est qu’un concert géant, et moi je suis la tête d’affiche, bébé !",
            false,
            new IdentityCard("Kevin Stardust", "filtrageGame/personnageCarteId/perso2.png", LocalDate.of(2034, 2, 14), LocalDate.of(2000, 9, 12)),
            new ArrayList<>(Arrays.asList(
                new Affaire("Micro doré", "Il chante dedans même quand personne ne l’écoute.", "filtrageGame/objets/pastille.png"),
                new Affaire("Paillettes", "Beaucoup trop de paillettes.", "filtrageGame/objets/pastille.png"),
                new Affaire("Lunettes étoilées", "Il dit que ça lui permet de 'voir le groove cosmique'.", "filtrageGame/objets/pastille.png")
            ))
        ));
    }

    //Getters
    public int getPositionChoix() {
        return positionChoix;
    }

    public boolean isFinishGame() {
        return finishGame;
    }

    public Personnage getCurrentPersonnage() {
        if (numPerso >= personnages.size()) return personnages.get(personnages.size() - 1);
        return personnages.get(numPerso);
    }

    public int  getNumPerso() {
        if (numPerso >= personnages.size()) {
            return personnages.size() - 1;
        }
        return numPerso;
    }

    public boolean getIsInterview(){
        return this.player.isInterview();
    }

    public boolean getSelected(){
        return this.selected;
    }

    public boolean isFouiller() {
        return isFouiller;
    }

    public boolean isQuestioning(){
        return isQuestioning;
    }

    public String getCurrentResonse(){
        return currentResponce;
    }
    public boolean isLookingId(){
        return isLookingId;
    }

    public Introduction getIntroduction() {
        return introduction;
    }

    public FinJeu getFinJeu() {
        return finJeu;
    }
}
