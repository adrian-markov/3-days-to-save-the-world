package com.popoline.gdx.render.miniJeux.virusGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.virusGame.Bug;
import com.popoline.core.miniJeux.virusGame.PLayerVirusGame;
import com.popoline.core.miniJeux.virusGame.VirusGame;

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
        if(!bug.isClear()) {
            shapeRenderer.setColor(Color.WHITE);
        }
        else{
            shapeRenderer.setColor(0,0,0,1);
        }
        shapeRenderer.rect(bug.getPosX(), bug.getPosY(), 20,20);
        shapeRenderer.end();
    }

    public void cliquer(float posXSouris, float posYSouris, PLayerVirusGame player , VirusGame virusGame){
        System.out.println("Souris écran : " + Gdx.input.getX() + ", " + Gdx.input.getY());
        System.out.println("Souris monde : " + posXSouris + ", " + posYSouris);
        if (!bug.isClear() && (posXSouris >= bug.getPosX() && posXSouris <= (bug.getPosX() + 20)) && (posYSouris >= bug.getPosY() && posYSouris <= (bug.getPosY() + 20))) {

            bug.isClicked();
            player.clique(bug);
            virusGame.removeVirus();
        }
    }

    public void dispose(){
        shapeRenderer.dispose();
    }

    public Bug getBug() {
        return bug;
    }
}
