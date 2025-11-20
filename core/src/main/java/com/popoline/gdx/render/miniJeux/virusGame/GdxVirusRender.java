package com.popoline.gdx.render.miniJeux.virusGame;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.virusGame.Bug;
import com.popoline.core.miniJeux.virusGame.PLayerVirusGame;
import com.popoline.core.miniJeux.virusGame.VirusGame;
import com.popoline.globalGraphic.render.miniJeux.virusGame.VirusRender;

public class GdxVirusRender extends VirusRender {
    private ShapeRenderer shapeRenderer;
    private Bug bug;

    public GdxVirusRender(Bug bug){
        this.bug = bug;
        shapeRenderer = new ShapeRenderer();
    }
    @Override
    public void afficherVirus(OrthographicCamera camera){
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        if(!bug.isClear()) {
            shapeRenderer.setColor(Color.WHITE);
        }
        else{
            shapeRenderer.setColor(Color.OLIVE);
        }
        shapeRenderer.rect(bug.getPosX(), bug.getPosY(), 10,10);
        shapeRenderer.end();
    }
    @Override
    public void cliquer(float posXSouris, float posYSouris, PLayerVirusGame player , VirusGame virusGame){
        if (!bug.isClear() && (posXSouris >= bug.getPosX() && posXSouris <= (bug.getPosX() + 20)) && (posYSouris >= bug.getPosY() && posYSouris <= (bug.getPosY() + 20))) {

            bug.isClicked();
            player.clique(bug);
            virusGame.removeVirus();
        }
    }
    @Override
    public void dispose(){
        shapeRenderer.dispose();
    }
    @Override
    public Bug getBug() {
        return bug;
    }
}
