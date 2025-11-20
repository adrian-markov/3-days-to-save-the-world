package com.popoline.globalGraphic.render.miniJeux.virusGame;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.virusGame.Amelioration;
import com.popoline.core.miniJeux.virusGame.PLayerVirusGame;
import com.popoline.core.miniJeux.virusGame.VirusGame;

public abstract class AmeliorationRender {

    public void afficherAmelioration(OrthographicCamera camera, float x, float y, SpriteBatch batch){}

    public void Acheter(float posXSouris, float posYSouris, PLayerVirusGame player , Amelioration amelioration, VirusGame virusGame){}

    public void dispose(){}

    public abstract Amelioration getAmelioration();
}
