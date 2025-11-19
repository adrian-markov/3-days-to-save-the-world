package com.popoline.gdx.render.miniJeux.virusGame;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.virusGame.Bug;

public class GdxVirusRender {
    private ShapeRenderer shapeRenderer;
    private Bug bug;

    public GdxVirusRender(Bug bug){
        this.bug = bug;
        shapeRenderer = new ShapeRenderer();
    }

    public void afficherVirus(OrthographicCamera camera){
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.circle(bug.getPosX(), bug.getPosY(), 10);
        shapeRenderer.end();
    }

    public void dispose(){
        shapeRenderer.dispose();
    }
}
