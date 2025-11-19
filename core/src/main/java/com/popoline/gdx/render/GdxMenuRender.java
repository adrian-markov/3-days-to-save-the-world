package com.popoline.gdx.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.miniJeux.Mission;
import com.popoline.globalGraphic.render.MenuRender;

public class GdxMenuRender extends MenuRender {
    private  BitmapFont fontLarge;
    private  BitmapFont fontSmall;
    private  DayManager dayManager;
    private  SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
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
        this.camera = camera;
        this.scoreSystem = new ScoreSystem();
        this.lettreFermee = new Texture("menu/lettreFermee.png");
        this.lettreOuverte = new Texture("menu/lettreOuverte.png");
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
        batch.begin();
        if(isOpen){
            menuOuvert();
        }else{
            menuFermer();
        }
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
                isOpen = !isOpen;
            }
        }
    }

    public void menuOuvert() {
        batch.draw(this.lettreOuverte, boxX + 5, 5);
        batch.draw(this.feuille, camera.position.x - (float) this.feuille.getWidth() / 2, camera.position.y - (float) this.feuille.getHeight() / 2);
        fontLarge.draw(batch, "Jour: " + dayManager.getDay(), camera.position.x - 28, camera.viewportHeight - 30);

        fontSmall.draw(batch, "Alien : " + scoreSystem.getScoreMechant(), camera.position.x - (float) this.feuille.getWidth() / 2 + 10, camera.viewportHeight - 50);
        fontSmall.draw(batch, "Humain : " + scoreSystem.getScoreGentil(), camera.position.x - (float) this.feuille.getWidth() / 2 + 10, camera.viewportHeight - 70);
        fontSmall.draw(batch, "Flemmard : " + scoreSystem.getScoreFlemmard(), camera.position.x - (float) this.feuille.getWidth() / 2 + 10, camera.viewportHeight - 90);

        fontLarge.draw(batch, "Missions", camera.position.x - 32, camera.viewportHeight - 110);
        for (int i = 0; i < dayManager.getMissions().size(); i++) {
            if (dayManager.getMissions().get(i).getDay() == dayManager.getDay()) {
                fontSmall.draw(batch, dayManager.getMissions().get(i).getMissionName(), camera.position.x - (float) this.feuille.getWidth() / 2 + 10, posMissionY);
                posMissionY-=10;
                fontSmall.draw(batch, "-> "+dayManager.getMissions().get(i).getMissionDescription(), camera.position.x - (float) this.feuille.getWidth() / 2 + 10, posMissionY);
                posMissionY -= 20;
            }
        }
    }

    public void menuFermer(){
        batch.draw(this.lettreFermee,boxX+5,5);
    }

    @Override
    public void dispose() {
        batch.dispose();
        fontSmall.dispose();
        fontLarge.dispose();
        shapeRenderer.dispose();
    }
}
