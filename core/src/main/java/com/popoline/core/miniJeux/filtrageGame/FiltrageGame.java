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
        creationPersonnages();

        finishGame = false;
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

    public void creationPersonnages() {
        personnages.add(new Personnage(
            "Jean Dupont",
            "Bonjour que me voulez vous ?",
            false,
            new IdentityCard("Jean Dupont", "photo_jean.png", LocalDate.of(2030, 5, 15), LocalDate.of(1995, 8, 21)),
            List.of(
                new Affaire("Carnet", "Un simple carnet avec des formules mathématiques dessus, c'est trop compliqué pour vous...", "carnet.png"),
                new Affaire("Pastilles", "C'est toujours bien d'avoir l'haleine fraîche", "pastilles.png")
            ))
        );

        personnages.add(new Personnage(
            "Marine Portier",
            "J'espère que ce ne sera pas long...",
            true,
            new IdentityCard("Marina Portiera", "photo_Marine.png", LocalDate.of(2027, 10, 1), LocalDate.of(1945, 1, 3)),
            List.of(
                new Affaire("Clé USB", "Une clé USB ? Elle doit sûrement contenir plein de secrets.", "cleUsb.png"),
                new Affaire("Crème", "Une crème pour les mains, pour les peaux sensibles j'imagine.", "creme.png")
            ))
        );

        personnages.add(new Personnage(
            "Bernard Frite",
            "Oh mince, j’ai encore perdu mon tournevis dans la friteuse...",
            false,
            new IdentityCard("Bernard Frite", "photo_bernard.png", LocalDate.of(2033, 8, 22), LocalDate.of(1972, 3, 19)),
            List.of(
                new Affaire("Tournevis", "Toujours utile, même pour les frites apparemment.", "tournevis.png"),
                new Affaire("Ticket de fast-food", "Daté de 2012. Il le garde 'au cas où'.", "ticket.png"),
                new Affaire("Casque de chantier", "On dirait qu’il ne le quitte jamais, même à table.", "casque.png")
            ))
        );

        personnages.add(new Personnage(
            "Alain Lumix",
            "Bonjour, je suis humain. J’adore manger... euh... des spaghettis, oui, humains aussi.",
            true,
            new IdentityCard("Alan Lumix", "photo_alain.png", LocalDate.of(2031, 4, 10), LocalDate.of(1994, 6, 30)),
            List.of(
                new Affaire("Fourchette électrique", "Elle vibre et émet de la lumière bleue. Très discret.", "fourchette.png"),
                new Affaire("Boîte de piles", "Il dit que c’est son 'en-cas préféré'.", "piles.png"),
                new Affaire("Lunettes à vision thermique", "Il prétend que c’est pour 'mieux lire dans le noir'.", "lunettes.png")
            ))
        );

        personnages.add(new Personnage(
            "Clara Tidy",
            "Un bureau bien rangé, c’est un esprit bien rangé. Le vôtre a l’air... désordonné.",
            false,
            new IdentityCard("Clara Tidy", "photo_clara.png", LocalDate.of(2032, 12, 1), LocalDate.of(1990, 7, 2)),
            List.of(
                new Affaire("Lingette désinfectante", "Elle en a un paquet pour chaque poche.", "lingette.png"),
                new Affaire("Marqueur", "Chaque objet est étiqueté, même ses étiquettes.", "marqueur.png"),
                new Affaire("Chronomètre", "Elle mesure combien de temps vous mettez à respirer.", "chrono.png")
            ))
        );

        personnages.add(new Personnage(
            "Gérard Pluton",
            "Oui oui, j’aime les trucs humains comme... les chaises et... les fromages.",
            true,
            new IdentityCard("Gerard Plouton", "photo_gerard.png", LocalDate.of(2035, 9, 9), LocalDate.of(1988, 1, 5)),
            List.of(
                new Affaire("Guide touristique de la Terre", "Très utilisé, avec des passages sur 'comment saluer un humain'.", "guide.png"),
                new Affaire("Télécommande", "Un seul bouton, marqué 'Retour'.", "telecommande.png"),
                new Affaire("Bracelet lumineux", "Il dit que c’est un bijou traditionnel... de Bretagne. Lumineuse, la Bretagne.", "bracelet.png"),
                new Affaire("Carte galactique", "Repliée dans un vieux ticket de métro. Très discret.", "carte.png")
            ))
        );

        personnages.add(new Personnage(
            "Nadia Verton",
            "Moi ? Une humaine. J’adore boire de l’eau et... dormir, parfois.",
            true,
            new IdentityCard("Nadia Vertonne", "photo_nadia.png", LocalDate.of(2030, 11, 11), LocalDate.of(1995, 3, 22)),
            List.of(
                new Affaire("Boîte d’air comprimé", "Elle dit que c’est son 'snack préféré'.", "air.png"),
                new Affaire("Gants en argent", "Elle prétend que c’est pour éviter les microbes... ou les radiations.", "gants.png"),
                new Affaire("Petit globe terrestre", "Elle s’en sert comme boussole. Mauvaise idée.", "globe.png"),
                new Affaire("Manuel 'Comment se comporter comme un humain'", "Chapitre 1 : Cligner des yeux. Elle prend des notes.", "manuelHumain.png")
            ))
        );

        // 🧑‍🎤 Humain excentrique, qu’on pourrait croire alien
        personnages.add(new Personnage(
            "Kevin Stardust",
            "La Terre n’est qu’un concert géant, et moi je suis la tête d’affiche, bébé !",
            false,
            new IdentityCard("Kevin Stardust", "photo_kevin.png", LocalDate.of(2034, 2, 14), LocalDate.of(2000, 9, 12)),
            List.of(
                new Affaire("Micro doré", "Il chante dedans même quand personne ne l’écoute.", "micro.png"),
                new Affaire("Paillettes", "Beaucoup trop de paillettes.", "paillettes.png"),
                new Affaire("Lunettes étoilées", "Il dit que ça lui permet de 'voir le groove cosmique'.", "lunettes.png")
            ))
        );
    }

}
