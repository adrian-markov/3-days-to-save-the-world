package com.popoline.gdx.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.popoline.core.ScoreSystem;

public class GdxFinJeuRender {
    private Texture imageFinGentil;
    private Texture imageFinMechant;
    private Texture imageFinFlemmard;
    private OrthographicCamera camera;
    private Viewport viewport;
    private static final float VIRTUAL_WIDTH = 1536f;
    private static final float VIRTUAL_HEIGHT = 1024f;
    private ScoreSystem scoreSystem;
    private  SpriteBatch batch;
    private BitmapFont fontLarge;
    private  BitmapFont fontSmall;
    private  BitmapFont fontTiny;

    GdxFinJeuRender(SpriteBatch batch, ScoreSystem scoreSystem) {
        this.scoreSystem=scoreSystem;
        this.batch=batch;
        camera = new OrthographicCamera();
        viewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, camera);
        viewport.apply();

        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();


        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();

        imageFinMechant = new Texture("finJeu/alienGentil.png");
        imageFinGentil = new Texture("finJeu/humain.png");
        imageFinFlemmard = new Texture("finJeu/alien.png");

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/finJeu3.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter paramSmall = new FreeTypeFontGenerator.FreeTypeFontParameter();

        paramSmall.size = 64;
        paramSmall.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontSmall = generator.generateFont(paramSmall);

        FreeTypeFontGenerator.FreeTypeFontParameter paramLarge = new FreeTypeFontGenerator.FreeTypeFontParameter();
        paramLarge.size = 128;
        paramLarge.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontLarge = generator.generateFont(paramLarge);

        FreeTypeFontGenerator.FreeTypeFontParameter paramTiny = new FreeTypeFontGenerator.FreeTypeFontParameter();
        paramTiny.size = 32;
        paramTiny.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontTiny = generator.generateFont(paramTiny);

        fontLarge.setColor(Color.WHITE);
        fontSmall.setColor(Color.WHITE);
    }

    public void afficherFin(){
        GlyphLayout layout = new GlyphLayout();
        float viewportWidth = viewport.getWorldWidth();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        if(scoreSystem.getScoreMechant()>scoreSystem.getScoreFlemmard() && scoreSystem.getScoreMechant()>scoreSystem.getScoreGentil()){
            batch.draw(imageFinMechant,0,0);
            layout.setText(fontLarge, "Les aliens sont \n avec vous!", fontLarge.getColor(), viewportWidth, Align.center, true);
            fontLarge.draw(batch, layout, 0, viewport.getWorldHeight() - 100);
            layout.setText(fontSmall, "Grace a tous vos efforts, les aliens ont pu envahir la terre facilement.\nVous formez une aliance avec eux!", fontSmall.getColor(), viewportWidth, Align.center, true);
            fontSmall.draw(batch, layout, 0, viewport.getWorldHeight() / 2f);
            layout.setText(fontTiny, "Par : \n Stephanie Gadko \n Adrian Markov\n Appoline Vautrin", fontSmall.getColor(), viewportWidth, Align.center, true);
            fontTiny.draw(batch, layout, 0, viewport.getWorldHeight() / 2f-300);
        }else if(scoreSystem.getScoreGentil()>scoreSystem.getScoreMechant() && scoreSystem.getScoreGentil()>scoreSystem.getScoreFlemmard()){
            batch.draw(imageFinGentil,0,0);
            layout.setText(fontLarge, "Vous avez triomphe \nface aux aliens !", fontLarge.getColor(), viewportWidth, Align.center, true);
            fontLarge.draw(batch, layout, 0, viewport.getWorldHeight() - 100);
            layout.setText(fontSmall, "Grace a tous vos efforts, les aliens ont pu etre\nchasser de la planete terre!\nLe monde vous remercie !", fontSmall.getColor(), viewportWidth, Align.center, true);
            fontSmall.draw(batch, layout, 0, viewport.getWorldHeight() / 2f);
            layout.setText(fontTiny, "Par : \n Stephanie Gadko \n Adrian Markov\n Appoline Vautrin", fontSmall.getColor(), viewportWidth, Align.center, true);
            fontTiny.draw(batch, layout, 0, viewport.getWorldHeight() / 2f-300);
        }
        else {
            batch.draw(imageFinFlemmard,0,0);
            layout.setText(fontLarge, "Le monde est perdu...", fontLarge.getColor(), viewportWidth, Align.center, true);
            fontLarge.draw(batch, layout, 0, viewport.getWorldHeight() - 100);
            layout.setText(fontSmall, "Vous n'avez pas fait d'effort, rien accomplie.\nVoila le resultat... \nLe monde est envahi pas les aliens !\n Et vous n'êtes rien...", fontSmall.getColor(), viewportWidth, Align.center, true);
            fontSmall.draw(batch, layout, 0, viewport.getWorldHeight() / 2f+150);
            layout.setText(fontTiny, "Par : \n Stephanie Gadko \n Adrian Markov\n Appoline Vautrin", fontSmall.getColor(), viewportWidth, Align.center, true);
            fontTiny.draw(batch, layout, 0, viewport.getWorldHeight() / 2f-300);
        }
        batch.end();
    }

    public void dispose(){
        batch.dispose();
    }
}
