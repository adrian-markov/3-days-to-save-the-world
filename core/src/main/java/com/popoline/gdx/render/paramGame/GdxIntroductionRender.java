package com.popoline.gdx.render.paramGame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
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
    public GdxIntroductionRender(Introduction introduction, SpriteBatch batch) {
        this.batch = batch;
        this.introduction = introduction;
        this.inputController = new GdxInputController();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/Minecraft.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter paramSmall = new FreeTypeFontGenerator.FreeTypeFontParameter();

        paramSmall.size = 16;
        paramSmall.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontSmall = generator.generateFont(paramSmall);

        FreeTypeFontGenerator.FreeTypeFontParameter paramLarge = new FreeTypeFontGenerator.FreeTypeFontParameter();
        paramLarge.size = 32;
        paramLarge.characters = FreeTypeFontGenerator.DEFAULT_CHARS;
        fontLarge = generator.generateFont(paramLarge);

        fontLarge.setColor(Color.WHITE);
        fontSmall.setColor(Color.WHITE);
        //fontLarge.getData().setScale(0.5f);
        //fontSmall.getData().setScale(0.5f);
    }
    @Override
    public void afficherIntro(){
        introduction.commencer(inputController.isSpacePressed(), inputController.isEchapPressed());
        batch.begin();
        fontLarge.draw(batch,introduction.getGameName(),0,0);
        fontSmall.draw(batch,introduction.getGameRules(),0,30);
        batch.end();
    };

    @Override
    public void dispose(){
        batch.dispose();
        fontLarge.dispose();
        fontSmall.dispose();
    }
}
