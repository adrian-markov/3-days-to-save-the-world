package com.popoline.gdx.render.miniJeux.filtrageGame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.popoline.core.miniJeux.filtrageGame.Affaire;
import com.popoline.core.miniJeux.filtrageGame.FiltrageGame;
import com.popoline.gdx.input.GdxInputControllerFiltrageGame;
import com.popoline.gdx.render.GdxOfficeRender;
import com.popoline.gdx.render.paramGame.GdxIntroductionRender;
import com.popoline.globalGraphic.render.miniJeux.filtrageGame.FiltrageGameRender;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.popoline.globalGraphic.render.paramGame.IntroductionRender;

import java.util.List;


public class GdxFiltrageGameRender extends FiltrageGameRender {
    private SpriteBatch batch;
    private Texture background, table;
    private FiltrageGame filtrageGame;
    private OrthographicCamera camera;
    private Viewport viewport;
    private BitmapFont font;
    private ShapeRenderer shapeRenderer;
    private Game game;
    private GdxPersonnageRender personnageRender;
    private int currentNumPero;
    private List<Affaire> currentObjects;
    private GdxListObjetRender listObjetRender;
    private GdxCarteIdentiteRender carteRender;
    private static final float VIRTUAL_WIDTH = 256f;
    private static final float VIRTUAL_HEIGHT = 144f;
    private IntroductionRender introductionRender;
    private GdxLineChoiceRender lineChoiceRender;
    private Screen office;

    public GdxFiltrageGameRender(Game game, Screen office) {
        this.office = office;
        this.game = game;
        create();
    }


    @Override public void create(){
        batch = new SpriteBatch();
        background = new Texture("filtrageGame/fondBureau.png");
        background.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        table = new Texture("filtrageGame/table.png");
        table.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        shapeRenderer = new ShapeRenderer();

        filtrageGame = new FiltrageGame(new GdxInputControllerFiltrageGame());
        lineChoiceRender = new GdxLineChoiceRender();

        camera = new OrthographicCamera();
        viewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, camera);
        viewport.apply();

        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("filtrageGame/font/arial.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 12;
        parameter.color = Color.WHITE;
        parameter.shadowOffsetX = 0;
        parameter.shadowOffsetY = 0;
        parameter.borderWidth = 0;
        parameter.minFilter = Texture.TextureFilter.Nearest;
        parameter.magFilter = Texture.TextureFilter.Nearest;

        font = generator.generateFont(parameter);
        generator.dispose();

        currentNumPero = filtrageGame.getNumPerso();
        this.introductionRender = new GdxIntroductionRender(filtrageGame.getIntroduction(),batch);
    };


    @Override public void resize(int width, int height) {
        viewport.update(width, height);

    };
    @Override public void render(float delta) {
        if(filtrageGame.getIntroduction().isStartGame()) {
            filtrageGame.update();
            if (personnageRender == null) {
                personnageRender = new GdxPersonnageRender(filtrageGame.getCurrentPersonnage(), batch);
                currentNumPero = filtrageGame.getNumPerso();
                listObjetRender = new GdxListObjetRender(filtrageGame.getCurrentPersonnage().getAffaires(), batch);
                carteRender = new GdxCarteIdentiteRender(batch, filtrageGame.getCurrentPersonnage());
            }

            if (!filtrageGame.getIsInterview() && !personnageRender.isGoingOut() && !personnageRender.isEntering()) {
                personnageRender.setIsGoingOut(true);
            }

            if (!personnageRender.isEntering() && !personnageRender.isGoingOut()) {
                if (filtrageGame.getNumPerso() != currentNumPero) {
                    personnageRender = new GdxPersonnageRender(filtrageGame.getCurrentPersonnage(), batch);
                    currentNumPero = filtrageGame.getNumPerso();
                    listObjetRender = new GdxListObjetRender(filtrageGame.getCurrentPersonnage().getAffaires(), batch);
                    carteRender = new GdxCarteIdentiteRender(batch, filtrageGame.getCurrentPersonnage());
                }
            }
            if (filtrageGame.isFinishGame()) {
                game.setScreen(new GdxOfficeRender(game));
                return;
            }
            Gdx.gl.glClearColor(0, 0, 0, 1);
            Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
            camera.update();
            batch.setProjectionMatrix(camera.combined);
            shapeRenderer.setProjectionMatrix(camera.combined);

            batch.begin();
            batch.draw(background, 0, 0);
            if (personnageRender != null) {
                personnageRender.render(delta);
            }
            batch.draw(table, 0, 0);
            batch.end();

            Gdx.gl.glEnable(GL20.GL_BLEND);
            Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(0, 0, 0, 0.6f);
            shapeRenderer.rect(0, 0, VIRTUAL_WIDTH, 40);
            shapeRenderer.end();

            Gdx.gl.glDisable(GL20.GL_BLEND);
            lineChoiceRender.placer(filtrageGame.getPositionChoix());

            batch.begin();
            if (filtrageGame.isFouiller()) {
                listObjetRender.drawObjects();
            } else if (filtrageGame.isQuestioning()) {
                font.draw(batch, filtrageGame.getCurrentResonse(), 1, 30);
            } else if (filtrageGame.isLookingId()) {
                carteRender.drawIdentityCard();
            } else {
                font.draw(batch, "Qui êtes-vous?", 5, 35);
                font.draw(batch, "Carte d'identité", 100, 35);
                font.draw(batch, "Fouiller", 200, 35);
                font.draw(batch, "Accepter", 70, 15);
                font.draw(batch, "Refuser", 130, 15);
            }
            batch.end();
            if (!filtrageGame.isFouiller() && !filtrageGame.isQuestioning()) {
                lineChoiceRender.drawLine();
            }
        } else if (filtrageGame.getIntroduction().isQuitter()) {
            game.setScreen(office);
            return;
        }else {
            introductionRender.afficherIntro();
        }
            batch.begin();
            if (filtrageGame.isFouiller()) {
                listObjetRender.drawObjects();
            } else if (filtrageGame.isQuestioning()) {
                font.draw(batch, filtrageGame.getCurrentResonse(), 1, 30);
            } else if (filtrageGame.isLookingId()) {
                carteRender.drawIdentityCard();
            } else {
                font.draw(batch, "Qui êtes-vous?", 5, 35);
                font.draw(batch, "Carte d'identité", 100, 35);
                font.draw(batch, "Fouiller", 200, 35);
                font.draw(batch, "Accepter", 70, 15);
                font.draw(batch, "Refuser", 130, 15);
            }
            batch.end();
            if (!filtrageGame.isFouiller() && !filtrageGame.isQuestioning()) {
                lineChoiceRender.drawLine();
            }
        } else if (filtrageGame.getIntroduction().isQuitter()) {
        game.setScreen(office);
        return;
    }else {
        introductionRender.afficherIntro();
    }
    };

    @Override public void dispose() {
        batch.dispose();
        background.dispose();
        table.dispose();
        lineChoiceRender.dispose();
        personnageRender.dispose();
        font.dispose();
        listObjetRender.dispose();
        carteRender.dispose();
    };
    @Override public void show() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
}
