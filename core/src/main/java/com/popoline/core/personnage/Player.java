package com.popoline.core.personnage;

import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.Office;

public class Player {
    private float x, y;
    private float speed = 100;
    private boolean facingRight = true;
    private boolean moving = false;

    public Player(float startX, float startY) {
        this.x = startX;
        this.y = startY;
    }

    public void move(boolean left, boolean right, boolean up, boolean down, float delta) {
        moving = false;
        if (left) {
            x -= speed * delta;
            facingRight = false;
            moving = true;
        }
        if (right) {
            x += speed * delta;
            facingRight = true;
            moving = true;
        }
        if (up) {
            y += speed * delta;
            moving = true;
        }
        if (down) {
            y -= speed * delta;
            moving = true;
        }
    }

    // ⬇⬇⬇ ICI le changement important
    public boolean interact(InteractiveObject objet, boolean buttonEIsClick, Office world){
        if (objet.isPlayerClose(x, y) && buttonEIsClick) {
            objet.interaction(world);
            return true;
        }
        return false;
    }

    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }
    public boolean isMoving() {
        return moving;
    }
    public boolean isFacingRight() {
        return facingRight;
    }
    public void setPosition(float newX, float newY){
        this.x = newX;
        this.y = newY;
    }
}
