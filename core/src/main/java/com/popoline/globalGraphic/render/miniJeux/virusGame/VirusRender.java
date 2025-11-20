package com.popoline.globalGraphic.render.miniJeux.virusGame;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.virusGame.Bug;
import com.popoline.core.miniJeux.virusGame.PLayerVirusGame;
import com.popoline.core.miniJeux.virusGame.VirusGame;

public abstract class VirusRender {


    public void afficherVirus(OrthographicCamera camera){}

    public void cliquer(float posXSouris, float posYSouris, PLayerVirusGame player , VirusGame virusGame){}

    public void dispose(){}

    public abstract Bug getBug();
}
