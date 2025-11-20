package com.popoline.gdx.render.miniJeux.virusGame;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.virusGame.Amelioration;
import com.popoline.core.miniJeux.virusGame.PLayerVirusGame;
import com.popoline.core.miniJeux.virusGame.VirusGame;
import com.popoline.globalGraphic.render.miniJeux.virusGame.AmeliorationRender;

public class GdxAmeliorationRender extends AmeliorationRender {
    private ShapeRenderer fondNoir;
    private Amelioration amelioration;
    private float x,y;
    private OrthographicCamera camera;
    private SpriteBatch batch;
    private BitmapFont fontLarge;
    private  BitmapFont fontSmall;
    private BitmapFont fontSmallSmall;
    public GdxAmeliorationRender(Amelioration amelioration, BitmapFont fontSmall, BitmapFont fontLarge) {
        this.amelioration = amelioration;
        this.fontSmall = fontSmall;
        this.fontLarge = fontLarge;

        this.amelioration = amelioration;
        fondNoir = new ShapeRenderer();
    }
    @Override
    public void afficherAmelioration(OrthographicCamera camera, float x, float y, SpriteBatch batch){
        this.x = x;
        this.y = y;
        this.camera = camera;
        this.batch = batch;
        this.fontSmallSmall = fontSmall;
        this.fontSmallSmall.getData().setScale(3);
        fondNoir.setProjectionMatrix(camera.combined);
        fondNoir.begin(ShapeRenderer.ShapeType.Line);
        fondNoir.setColor(Color.BLACK);
        fondNoir.rect(x-99,y-55,98,30);
        fondNoir.end();
        fontSmallSmall.draw(batch,amelioration.getTitre(),x-98,y-55);
        fontSmallSmall.draw(batch,amelioration.getDescription(),x-89,y-55);

    }
    @Override
    public void Acheter(float posXSouris, float posYSouris, PLayerVirusGame player , Amelioration amelioration, VirusGame virusGame){
        if (!amelioration.isBought() && (posXSouris >= x && posXSouris <= (y + 20)) && (posYSouris >= x && posYSouris <= y )) {
            amelioration.setIsBought(true);
            player.acheterAmelioration(amelioration, virusGame, 1,2);
        }
    }
    @Override
    public void dispose(){
        fondNoir.dispose();
        fontSmall.dispose();
        fontLarge.dispose();
        fontSmallSmall.dispose();
    }
@Override
public Amelioration getAmelioration(){
        return amelioration;
    }
}
