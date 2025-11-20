package com.popoline.core.objetsBureau;

import com.popoline.core.Office;

public abstract class InteractiveObject {
    protected float x, y;
    protected String message = "Rien à dire la dessus";

    public InteractiveObject(float x, float y) {
        this.x = x;
        this.y = y;
    }


    public void interaction() {
        System.out.println(message);
    }


    public void interaction(Office world) {
        world.startInteraction(message);
    }

    public boolean isPlayerClose(float playerX, float playerY) {
        float distance = 16f;
        return Math.abs(playerX - x) < distance && Math.abs(playerY - y) < distance;
    }

    public String getMessage() {
        return message;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }
}
