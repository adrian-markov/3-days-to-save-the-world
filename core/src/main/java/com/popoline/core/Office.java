package com.popoline.core;

import com.popoline.core.objetsBureau.TableRonde;
import com.popoline.globalGraphic.input.InputController;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.personnage.Player;

import java.util.ArrayList;
import java.util.List;

public class Office {
    private InteractiveObject lastInteracted;
    private final Player player;
    private ScoreSystem scoreSystem;

    private final List<InteractiveObject> objects;
    private final InputController input;
    private DayManager dayManager;
    private final List<Rect> collisions;

    private final Tuto tuto;

    private String interactionMessage = "";
    private float interactionTimer = 0f;
    private boolean deskCustomizationActive = false;
    private boolean startFiltrageGame = false;
    private boolean commencerJeu = false;
    private boolean finJeu = false;
    public Office(InputController input, List<InteractiveObject> objets) {
        this.objects = objets;
        this.input = input;
        this.player = new Player(10, 80);
        this.collisions = new ArrayList<>();
        this.tuto = new Tuto();
        this.scoreSystem = new ScoreSystem();
        this.dayManager = new DayManager(scoreSystem);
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
            boolean interacted = player.interact(objet, input.isEPressed(), this);
            if (interacted) {
                interactionMessage = objet.getMessage();
                interactionTimer = 2f;
                lastInteracted = objet;

                objet.interaction(this);
                if (interactionMessage == null || interactionMessage.isEmpty()) {
                    startInteraction(objet.getMessage());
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

        if (interactionTimer > 0f) {
            interactionTimer -= delta;
            if (interactionTimer < 0f) interactionTimer = 0f;
        }

        if(dayManager.getDay() == 4){
            finJeu = true;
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


    public void startInteraction(String msg) {
        startInteraction(msg, 4f);
    }

    public void startInteraction(String msg, float duration) {
        this.interactionMessage = (msg != null) ? msg : "";
        this.interactionTimer = duration;
    }

    public void startFiltrageGame(){startFiltrageGame = true;}
    public boolean isStartFiltrageGame(){return startFiltrageGame;}
    public String getInteractionMessage() {
        return interactionMessage;
    }

    public float getInteractionTimer() {
        return interactionTimer;
    }

    public InteractiveObject getLastInteracted() {
        return lastInteracted;
    }

    public void setLastInteracted(InteractiveObject obj) {
        lastInteracted = obj;
    }

    public void clearLastInteracted() {
        this.lastInteracted = null;
    }

    public Tuto getTuto() {
        return tuto;
    }

    public void startDeskCustomization() {
        deskCustomizationActive = true;
    }

    public void stopDeskCustomization() {
        deskCustomizationActive = false;
    }

    public boolean isDeskCustomizationActive() {
        return deskCustomizationActive;
    }

    public DayManager getDayManager() {
        return dayManager;
    }

    public ScoreSystem getScoreSystem() {
        return scoreSystem;
    }

    public boolean openMenu(){
        return true;
    }

    public boolean getCommencerJeu() {
        return commencerJeu;
    }

    public void setCommencerJeu(boolean commencerJeu) {
        this.commencerJeu = commencerJeu;
    }

    public boolean isFinJeu() {
        return finJeu;
    }
}
