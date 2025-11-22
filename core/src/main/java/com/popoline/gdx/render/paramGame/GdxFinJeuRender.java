package com.popoline.gdx.render.paramGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.popoline.core.miniJeux.FinJeu;
import com.popoline.core.miniJeux.Introduction;
import com.popoline.gdx.input.GdxInputController;
import com.popoline.globalGraphic.input.InputController;
import com.popoline.globalGraphic.render.paramGame.FinJeuRender;
import com.popoline.globalGraphic.render.paramGame.IntroductionRender;

public class GdxFinJeuRender extends FinJeuRender {
    private FinJeu finJeu;
    private SpriteBatch batch;
    private BitmapFont fontLarge;
    private  BitmapFont fontSmall;
    private InputController inputController;
    private Screen office;
    private ShapeRenderer shapeRenderer;
    private OrthographicCamera camera;
    private Viewport viewport;
    private int currentVirusIndex = 0;
    private static final float VIRTUAL_WIDTH = 512f;
    private static final float VIRTUAL_HEIGHT = 288f;
    private int finPoint;
    private String finType;
    public GdxFinJeuRender(FinJeu finJeu, SpriteBatch batch) {

        this.batch = batch;
        this.finJeu = finJeu;
        this.inputController = new GdxInputController();

        camera = new OrthographicCamera();
        viewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, camera);
        viewport.apply();

        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/Minecraft.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter paramSmall = new FreeTypeFontGenerator.FreeTypeFontParameter();

        paramSmall.size = 16;
        paramSmall.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontSmall = generator.generateFont(paramSmall);

        FreeTypeFontGenerator.FreeTypeFontParameter paramLarge = new FreeTypeFontGenerator.FreeTypeFontParameter();
        paramLarge.size = 32;
        paramLarge.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontLarge = generator.generateFont(paramLarge);

        fontLarge.setColor(Color.BLACK);
        fontSmall.setColor(Color.BLACK);
        shapeRenderer = new ShapeRenderer();

    }
    @Override
    public void afficherFin(){
        this.finPoint = finJeu.getPoints();
        if(finJeu.getType() == "mechant"){
            finType = "Alien";
        }
        if(finJeu.getType() == "gentil"){
            finType = "Humain";
        }
        if (finJeu.getType() == "flemmard"){
            finType = "Flemmard";
        }
        finJeu.retourMenu(inputController.isSpacePressed());
        Gdx.gl.glClearColor(1,91,192,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        afficherFond(worldWidth, worldHeight);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        fontLarge.draw(batch,"Recapitulatif de la mission",10,worldHeight-30);
        fontSmall.draw(batch,
            "Vous venez de terminer votre mission !\n" +
                "\n" +
                "Repartition des points : \n" +
                "\n" +
                "\n" +
                finType+" : + "+finPoint+"\n" +
                "\n" +
                "\n" +
                "Appuyer sur ESPACE pour retourner au jeu"
            ,10,worldHeight-60);
        batch.end();
    };
    public void afficherFond(float worldWidth, float worldHeight){
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.LIGHT_GRAY);
        shapeRenderer.rect(0, 0, worldWidth, worldHeight);
        shapeRenderer.end();

    }
    @Override
    public void dispose(){
        batch.dispose();
        fontLarge.dispose();
        fontSmall.dispose();
    }
}
