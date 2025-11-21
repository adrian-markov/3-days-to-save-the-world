package com.popoline.gdx.render.paramGame;

import com.badlogic.gdx.Game;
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
import com.popoline.core.miniJeux.Introduction;
import com.popoline.gdx.input.GdxInputController;
import com.popoline.globalGraphic.input.InputController;
import com.popoline.globalGraphic.render.paramGame.IntroductionRender;

public class GdxIntroductionRender extends IntroductionRender {
    Introduction introduction;
    SpriteBatch batch;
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

    public GdxIntroductionRender(Introduction introduction, SpriteBatch batch) {

        this.batch = batch;
        this.introduction = introduction;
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
    public void afficherIntro(){
        introduction.commencer(inputController.isSpacePressed(), inputController.isEchapPressed());
        Gdx.gl.glClearColor(1,91,192,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        afficherFond(worldWidth, worldHeight);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        fontLarge.draw(batch,introduction.getGameName(),10,worldHeight-30);
        fontSmall.draw(batch,introduction.getGameRules(),10,worldHeight-60);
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
