package com.popoline.core.objetsBureau;

public abstract class InteractiveObject {
    protected float x,y;
    protected String message = "Rien à dire la dessus";
    public InteractiveObject(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void interaction(){
        System.out.println(message);
    };

    public boolean isPlayerClose(float playerX, float playerY) {
        return Math.abs(playerX - x) < 16 && Math.abs(playerY - y) < 16;
    }
}
