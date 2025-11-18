package com.popoline.core;

import com.popoline.globalGraphic.input.InputController;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.personnage.Player;

import java.util.ArrayList;
import java.util.List;

public class Office {
    private final Player player;
    private final List<InteractiveObject> objects;
    private final InputController input;
    private final DayManager dayManager = new DayManager();
    private final List<Rect> collisions;

    // pour l’affichage du message en jeu
    private String interactionMessage = "";
    private float interactionTimer = 0f; // en secondes

    // --- Missions ---

    private boolean missionCafeActive = false;
    private boolean missionCafeTerminee = false;


    private boolean missionBureauActive = false;
    private boolean missionBureauTerminee = false;

    public Office(InputController input, List<InteractiveObject> objets) {
        this.objects = objets;
        this.input = input;
        this.player = new Player(16, 40);
        this.collisions = new ArrayList<>();
    }

    public void update(float delta) {
        float oldX = player.getX();
        float oldY = player.getY();

        // déplacement
        player.move(
            input.isLeftPressed(),
            input.isRightPressed(),
            input.isUpPressed(),
            input.isDownPressed(),
            delta
        );

        // interactions
        for (InteractiveObject objet : objects) {
            boolean interacted = player.interact(objet, input.isEPressed());
            if (interacted) {

                interactionMessage = "";
                interactionTimer = 0f;


                objet.interaction(this);


                if (interactionMessage == null || interactionMessage.isEmpty()) {
                    startInteraction(objet.getMessage(), 3f); // 2 secondes
                }
            }
        }

        // collisions
        Rect playerRect = new Rect(player.getX(), player.getY(), 32, 3);
        for (Rect rect : collisions) {
            if (playerRect.overlaps(rect)) {
                player.setPosition(oldX, oldY);
                break;
            }
        }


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
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public boolean overlaps(Rect other) {
            return x < other.x + other.width && x + width > other.x &&
                y < other.y + other.height && y + height > other.y;
        }
    }

    public Player getPlayer() {
        return player;
    }

    // Affichage des messages

    public void startInteraction(String msg) {
        startInteraction(msg, 3f);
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

    // Missions

    public void setMissionCafeActive(boolean active) {
        this.missionCafeActive = active;
    }

    public boolean isMissionCafeActive() {
        return missionCafeActive;
    }

    public void setMissionCafeTerminee(boolean terminee) {
        this.missionCafeTerminee = terminee;
    }

    public boolean isMissionCafeTerminee() {
        return missionCafeTerminee;
    }


    public void setMissionBureauActive(boolean active) {
        this.missionBureauActive = active;
    }

    public boolean isMissionBureauActive() {
        return missionBureauActive;
    }

    public void setMissionBureauTerminee(boolean terminee) {
        this.missionBureauTerminee = terminee;
    }

    public boolean isMissionBureauTerminee() {
        return missionBureauTerminee;
    }
}

