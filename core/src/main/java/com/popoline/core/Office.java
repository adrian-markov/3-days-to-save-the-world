package com.popoline.core;

import com.popoline.globalGraphic.input.InputController;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.personnage.Player;

import java.util.ArrayList;
import java.util.List;

public class Office {
    private InteractiveObject lastInteracted;
    private final Player player;
    private final List<InteractiveObject> objects;
    private final InputController input;
    private final DayManager dayManager = new DayManager();
    private final List<Rect> collisions;

    // Tuto / missions
    private final Tuto tuto;

    // pour l’affichage du message en jeu
    private String interactionMessage = "";
    private float interactionTimer = 0f; // en secondes

    public Office(InputController input, List<InteractiveObject> objets) {
        this.objects = objets;
        this.input = input;
        this.player = new Player(16, 40);
        this.collisions = new ArrayList<>();
        this.tuto = new Tuto();      // ✅ gestion des missions déportée ici
    }

    public void update(float delta) {
        float oldX = player.getX();
        float oldY = player.getY();

        // Déplacement
        player.move(
            input.isLeftPressed(),
            input.isRightPressed(),
            input.isUpPressed(),
            input.isDownPressed(),
            delta
        );

        // Interactions
        for (InteractiveObject objet : objects) {
            boolean interacted = player.interact(objet, input.isEPressed());
            if (interacted) {
                interactionMessage = objet.getMessage();
                interactionTimer = 2f; // afficher pendant 2 secondes
                lastInteracted = objet; // Met à jour le dernier objet interactif
                // reset de l'ancien message
                interactionMessage = "";
                interactionTimer = 0f;

                // on laisse l'objet gérer l'interaction avec accès au monde
                objet.interaction(this);

                // fallback : si l'objet n'a pas défini de message via startInteraction(),
                // on garde l'ancien comportement qui affiche getMessage()
                if (interactionMessage == null || interactionMessage.isEmpty()) {
                    startInteraction(objet.getMessage()); // utilise la durée par défaut
                }
            }
        }

        // Collisions
        Rect playerRect = new Rect(player.getX(), player.getY(), 20, 3);
        for (Rect rect : collisions){
            if (playerRect.overlaps(rect)){
                player.setPosition(oldX, oldY);
                break;
            }
        }

        // Décrémenter le timer
        if (interactionTimer > 0f) {
            interactionTimer -= delta;
            if (interactionTimer < 0f) interactionTimer = 0f;
        }
    }

    public void addCollision(float x, float y, float width, float height) {
        collisions.add(new Rect(x, y, width, height));
    }

    public void endDay() {
        dayManager.passDay();
        dayManager.crashDayMission();
    }

    public static class Rect {
        public float x, y, width, height;

        public Rect(float x, float y, float width, float height) {
            this.x = x; this.y = y; this.width = width; this.height = height;
        }

        public boolean overlaps(Rect other) {
            return x < other.x + other.width && x + width > other.x &&
                y < other.y + other.height && y + height > other.y;
        }
    }

    public Player getPlayer() {
        return player;
    }

    // Getters pour le rendu


    public void startInteraction(String msg) {
        // tu peux changer ici la durée par défaut
        startInteraction(msg, 4f); // ex: 4 secondes
    }

    public void startInteraction(String msg, float duration) {
        this.interactionMessage = (msg != null) ? msg : "";
        this.interactionTimer = duration;
    }

    public String getInteractionMessage() {
        return interactionMessage;
    }

    public float getInteractionTimer() {
        return interactionTimer;
    }

    // Getter et setter pour le dernier objet interacté
    public InteractiveObject getLastInteracted() {
        return lastInteracted;
    }

    public void setLastInteracted(InteractiveObject obj) {
        lastInteracted = obj;
    }


    public Tuto getTuto() {
        return tuto;
    }
}
