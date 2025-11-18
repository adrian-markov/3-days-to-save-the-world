package com.popoline.gdx.render;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.globalGraphic.render.MenuRender;

public class GdxMenuRender extends MenuRender {
    private  BitmapFont font;
    private  DayManager dayManager;
    private  SpriteBatch batch;
    private ShapeRenderer shapeRenderer;

    public GdxMenuRender(BitmapFont font, SpriteBatch batch, DayManager dayManager) {
        this.font = font;
        this.batch = batch;
        this.dayManager = dayManager;
        this.shapeRenderer = new ShapeRenderer();
        font.setColor(Color.BLACK);
    }

    @Override
    public void afficherMenu(float widthScreen, float heightScreen) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.LIGHT_GRAY);
        shapeRenderer.rect(0, heightScreen-60, widthScreen,heightScreen/6);
        shapeRenderer.end();
        batch.begin();
        font.draw(batch, "Jour: " + dayManager.getDay(), 100, 230);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        shapeRenderer.dispose();
    }
}
