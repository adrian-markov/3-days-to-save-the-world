package com.popoline.gdx.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.globalGraphic.render.MenuRender;

public class GdxMenuRender extends MenuRender {
    private  BitmapFont fontLarge;
    private  BitmapFont fontSmall;
    private  DayManager dayManager;
    private  SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private ShapeRenderer barreAlien;
    private ShapeRenderer barreHumain;
    private ShapeRenderer barreFlemmard;
    private ShapeRenderer barreBlanche;
    private OrthographicCamera camera;
    private ScoreSystem scoreSystem;
    private Texture lettreFermee;
    private Texture lettreOuverte;
    private Texture feuille;
    private boolean isOpen;
    private Vector3 clickPos;
    private float boxX, boxY = 0;
    private float posMissionY;

    public GdxMenuRender(SpriteBatch batch, DayManager dayManager, OrthographicCamera camera) {
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/Minecraft.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter paramSmall = new FreeTypeFontGenerator.FreeTypeFontParameter();

        paramSmall.size = 16;
        paramSmall.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontSmall = generator.generateFont(paramSmall);

        FreeTypeFontGenerator.FreeTypeFontParameter paramLarge = new FreeTypeFontGenerator.FreeTypeFontParameter();
        paramLarge.size = 32;
        paramLarge.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontLarge = generator.generateFont(paramLarge);

        this.batch = batch;
        this.dayManager = dayManager;
        this.shapeRenderer = new ShapeRenderer();
        this.barreAlien = new ShapeRenderer();
        this.barreHumain = new ShapeRenderer();
        this.barreFlemmard = new ShapeRenderer();
        this.barreBlanche = new ShapeRenderer();
        this.camera = camera;
        this.scoreSystem = new ScoreSystem();
        this.lettreFermee = new Texture("menu/lettreFermee1.png");
        this.lettreOuverte = new Texture("menu/lettreOuverte1.png");
        this.feuille = new Texture("menu/feuille.png");
        this.isOpen = false;
        fontLarge.setColor(Color.BLACK);
        fontSmall.setColor(Color.BLACK);
        fontLarge.getData().setScale(0.5f);
        fontSmall.getData().setScale(0.5f);
        clickPos = camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
    }

    @Override
    public void afficherMenu() {
        boxX = camera.position.x - camera.viewportWidth / 2f;
        boxY = camera.position.y + camera.viewportHeight / 2f- (camera.viewportHeight / 6);
        posMissionY = camera.viewportHeight - 130;
        gestionMenu();
        if(isOpen){
            batch.begin();
            menuOuvert();
            batch.end();
            barreAlienRender();
            barreHumainRender();
            barreFlemmardRender();
        }else{
            batch.begin();
            menuFermer();
            batch.end();

        }
    }

    @Override
    public void gestionMenu(){
        if (Gdx.input.justTouched()) {
            Vector3 clickPos = camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            float lettreX = boxX + 5;
            float lettreY = boxY-5;
            float lettreWidth = lettreFermee.getWidth();
            float lettreHeight = lettreFermee.getHeight();
            if (clickPos.x >= lettreX && clickPos.x <= lettreX + lettreWidth &&
                clickPos.y >= lettreY && clickPos.y <= lettreY + lettreHeight) {
                isOpen = !isOpen;
            }
        }
    }
    @Override
    public void menuOuvert() {
        batch.draw(this.lettreOuverte, boxX+5, boxY-20);
        batch.draw(this.feuille, camera.position.x - (float) this.feuille.getWidth() / 2, camera.position.y - (float) this.feuille.getHeight() / 2);
        fontLarge.draw(batch, "Jour: " + dayManager.getDay(), camera.position.x - 28, camera.viewportHeight - 30);

        fontSmall.draw(batch, "Alien : ", camera.position.x - (float) this.feuille.getWidth() / 2 + 10, camera.viewportHeight - 50);
        fontSmall.draw(batch, "Humain : ", camera.position.x - (float) this.feuille.getWidth() / 2 + 10, camera.viewportHeight - 70);
        fontSmall.draw(batch, "Flemmard : ", camera.position.x - (float) this.feuille.getWidth() / 2 + 10, camera.viewportHeight - 90);

        fontLarge.draw(batch, "Missions", camera.position.x - 32, camera.viewportHeight - 110);
        for (int i = 0; i < dayManager.getMissions().size(); i++) {
            if (dayManager.getMissions().get(i).getDay() == dayManager.getDay()) {
                fontSmall.draw(batch, ">>"+dayManager.getMissions().get(i).getMissionName()+"<<", camera.position.x - (float) this.feuille.getWidth() / 2 + 10, posMissionY);
                posMissionY-=10;
                fontSmall.draw(batch, dayManager.getMissions().get(i).getMissionDescription(), camera.position.x - (float) this.feuille.getWidth() / 2 + 10, posMissionY);
                posMissionY -= 20;
            }
        }
    }
    @Override
    public void menuFermer(){
        batch.draw(this.lettreFermee,boxX+5,boxY-5);
    }

    @Override
    public void dispose() {
        batch.dispose();
        fontSmall.dispose();
        fontLarge.dispose();
        shapeRenderer.dispose();
    }
    @Override
    public void barreAlienRender(){
        shapeRenderer.setProjectionMatrix(camera.combined);
        barreAlien.setProjectionMatrix(camera.combined);
        barreBlanche.setProjectionMatrix(camera.combined);

        float x = camera.position.x;
        float y = camera.position.y + camera.viewportHeight / 2 - 50;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.rect(x - 1, y - 1, 82, 4);
        shapeRenderer.end();

        barreBlanche.begin(ShapeRenderer.ShapeType.Filled);
        barreBlanche.setColor(Color.WHITE);
        barreBlanche.rect(x, y,80, 2);
        barreBlanche.end();

        barreAlien.begin(ShapeRenderer.ShapeType.Filled);
        barreAlien.setColor(Color.OLIVE);
        barreAlien.rect(x, y, (float) (scoreSystem.getScoreMechant()*0.80), 2);

        barreAlien.end();
    }
    @Override
    public void barreHumainRender(){
        shapeRenderer.setProjectionMatrix(camera.combined);
        barreHumain.setProjectionMatrix(camera.combined);
        barreBlanche.setProjectionMatrix(camera.combined);

        float x = camera.position.x;
        float y = camera.position.y + camera.viewportHeight / 2 - 70;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.rect(x - 1, y - 1, 82, 4);
        shapeRenderer.end();

        barreBlanche.begin(ShapeRenderer.ShapeType.Filled);
        barreBlanche.setColor(Color.WHITE);
        barreBlanche.rect(x, y,80, 2);
        barreBlanche.end();

        barreAlien.begin(ShapeRenderer.ShapeType.Filled);
        barreAlien.setColor(Color.FIREBRICK);
        barreAlien.rect(x, y, (float) (scoreSystem.getScoreGentil()*0.80), 2);
        barreAlien.end();

    }

    @Override
    public void barreFlemmardRender(){
        shapeRenderer.setProjectionMatrix(camera.combined);
        barreFlemmard.setProjectionMatrix(camera.combined);
        barreBlanche.setProjectionMatrix(camera.combined);

        float x = camera.position.x;
        float y = camera.position.y + camera.viewportHeight / 2 - 90;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.rect(x - 1, y - 1, 82, 4);
        shapeRenderer.end();

        barreBlanche.begin(ShapeRenderer.ShapeType.Filled);
        barreBlanche.setColor(Color.WHITE);
        barreBlanche.rect(x, y,80, 2);
        barreBlanche.end();

        barreFlemmard.begin(ShapeRenderer.ShapeType.Filled);
        barreFlemmard.setColor(Color.GOLDENROD);
        barreFlemmard.rect(x, y, (float) (scoreSystem.getScoreFlemmard()*0.80), 2);
        barreFlemmard.end();
    }
    @Override
    public void setOpen(boolean isOpen){
        this.isOpen = isOpen;
    }
}
