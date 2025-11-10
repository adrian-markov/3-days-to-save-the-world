package com.popoline.globalGraphic.render;


import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.popoline.core.personnage.Player;

public abstract class PlayerRender {
    public void createPlayerRender(Player player){};
    public void render(SpriteBatch batch, float delta){};
    public float getHeight(){return 0;};
    public float getWidth(){return 0;};
    public void dispose(){};
}
