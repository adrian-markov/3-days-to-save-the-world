package com.popoline.gdx.render.miniJeux.filtrageGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.popoline.core.miniJeux.filtrageGame.Personnage;
import com.popoline.globalGraphic.render.miniJeux.filtrageGame.CarteIdentiteRender;

public class GdxCarteIdentiteRender extends CarteIdentiteRender {
    private Batch batch;
    private Texture texturePhoto;
    private Texture textureCarte;
    private BitmapFont font;
    private Personnage personnage;

    public GdxCarteIdentiteRender(Batch batch, Personnage personnage) {
        this.texturePhoto = new Texture(personnage.getIdentityCard().getPhoto());
        this.textureCarte = new Texture("filtrageGame/carteIdentite.png");
        this.batch = batch;
        this.personnage = personnage;
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("filtrageGame/font/arial.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 12;
        parameter.color = Color.BLACK;
        parameter.shadowOffsetX = 0;
        parameter.shadowOffsetY = 0;
        parameter.borderWidth = 0;
        parameter.minFilter = Texture.TextureFilter.Nearest;
        parameter.magFilter = Texture.TextureFilter.Nearest;

        font = generator.generateFont(parameter);
        generator.dispose();
    }
    @Override
    public void drawIdentityCard(){
        batch.draw(textureCarte,30,20);
        batch.draw(texturePhoto,130,45);
        font.draw(batch, personnage.getIdentityCard().getName(), 35, 100);
        font.draw(batch, personnage.getIdentityCard().getExpiraton(), 30, 75);
        font.draw(batch,personnage.getIdentityCard().getBirthdate(), 30, 50);
    }
    @Override
    public void dispose(){
        batch.dispose();
        font.dispose();
    }

}
