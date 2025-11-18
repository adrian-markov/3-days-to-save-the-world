package com.popoline.gdx.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.globalGraphic.render.MenuRender;

public class GdxMenuRender extends MenuRender {
    private  BitmapFont font;
    private  DayManager dayManager;
    private  SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private OrthographicCamera camera;
    private ScoreSystem scoreSystem;
    private Texture lettreFermee;
    private Texture lettreOuverte;
    private boolean isOpen;
    private Vector3 clickPos;
    private float boxX, boxY, boxWidth, boxHeight = 0;
    public GdxMenuRender(SpriteBatch batch, DayManager dayManager, OrthographicCamera camera) {
        this.font = new BitmapFont();
        this.batch = batch;
        this.dayManager = dayManager;
        this.shapeRenderer = new ShapeRenderer();
        this.camera = camera;
        this.scoreSystem = new ScoreSystem();
        this.lettreFermee = new Texture("menu/lettreFermee.png");
        this.lettreOuverte = new Texture("menu/lettreOuverte.png");
        this.isOpen = false;
        font.setColor(Color.BLACK);
        font.getData().setScale(0.5f);
        clickPos = camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

    }

    @Override
    public void afficherMenu() {
        boxX = camera.position.x - camera.viewportWidth / 2f;
        boxY = camera.position.y + camera.viewportHeight / 2f- (camera.viewportHeight / 6);
        gestionMenu();
        batch.begin();
        if(isOpen){
            batch.draw(this.lettreOuverte, boxX+5, 5);
        }else{
            batch.draw(this.lettreFermee,boxX+5,5);
        }
//
//        font.draw(batch, "Jour: " + dayManager.getDay(), boxX+10, boxY+camera.viewportHeight / 6 /2 + font.getXHeight());
//
//        font.draw(batch, "Alien: " + scoreSystem.getScoreMechant(), boxX+70, boxY+camera.viewportHeight / 6 /2 + font.getXHeight());
//        font.draw(batch, "Humain: " + scoreSystem.getScoreGentil(), boxX+130, boxY+camera.viewportHeight / 6 /2 + font.getXHeight());
//        font.draw(batch, "Flemmard: " + scoreSystem.getScoreFlemmard(), boxX+210, boxY+camera.viewportHeight / 6 /2 + font.getXHeight());

        batch.end();
    }

    public void gestionMenu(){
        if (Gdx.input.justTouched()) {
            Vector3 clickPos = camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            float lettreX = boxX + 5;
            float lettreY = 5;
            float lettreWidth = lettreFermee.getWidth();
            float lettreHeight = lettreFermee.getHeight();
            if (clickPos.x >= lettreX && clickPos.x <= lettreX + lettreWidth &&
                clickPos.y >= lettreY && clickPos.y <= lettreY + lettreHeight) {
                isOpen = true;
            }
            else  {
                isOpen = false;
            }
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        shapeRenderer.dispose();
    }
}
