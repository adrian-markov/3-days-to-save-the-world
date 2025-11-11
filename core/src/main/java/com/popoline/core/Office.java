package com.popoline.core;

import com.badlogic.gdx.math.Rectangle;
import com.popoline.globalGraphic.input.InputController;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.personnage.Player;
import com.popoline.globalGraphic.render.PlayerRender;
import org.w3c.dom.css.Rect;

import java.util.ArrayList;
import java.util.List;

public class Office {
    private final Player player;
    private final List<InteractiveObject> objects;
    private final InputController input;
    private final DayManager dayManager = new DayManager();
    private final List<Rect> collisions;

    public Office(InputController input, List<InteractiveObject> objets) {
        this.objects = objets;
        this.input = input;
        this.player = new Player(50, 50);
        this.collisions =  new ArrayList<>();
    }

    public void update(float delta) {
        float oldX = player.getX();
        float oldY = player.getY();
        player.move(
            input.isLeftPressed(),
            input.isRightPressed(),
            input.isUpPressed(),
            input.isDownPressed(),
            delta
        );
        for (InteractiveObject objet : objects) {
            player.interact(objet, input.isEPressed());
        }

        Rect playerRect = new Rect(player.getX(), player.getY(), 32, 3);
        for (Rect rect : collisions){
            if (playerRect.overlaps(rect)){
                player.setPosition(oldX, oldY);
                break;
            }
        }
    }

    public void addCollision(float x, float y, float width, float height){
        collisions.add(new Rect(x, y, width, height));
    }
    public void endDay(){
        dayManager.passDay();
        dayManager.crashDayMission();
    }

    public static class Rect {
        public float x, y, width, height;
        public Rect(float x, float y, float width, float height){
            this.x = x; this.y = y; this.width = width; this.height = height;
        }
        public boolean overlaps(Rect other){
            return x < other.x + other.width && x + width > other.x &&
                y < other.y + other.height && y + height > other.y;
        }
    }
    public Player getPlayer() {
        return player;
    }
}
