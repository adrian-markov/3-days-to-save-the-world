package com.popoline.gdx.render.miniJeux.filtrageGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.globalGraphic.render.miniJeux.filtrageGame.LineChoiceRender;

public class GdxLineChoiceRender extends LineChoiceRender {
    private float x1,y,x2;
    private OrthographicCamera camera;
    ShapeRenderer shapeRenderer = new ShapeRenderer();
    public GdxLineChoiceRender(OrthographicCamera camera) {
        this.camera = camera;
    }

    @Override
    public void drawLine(){
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.line(this.x1, this.y, this.x2, this.y);
        shapeRenderer.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);
    };

    @Override
    public void placer(int position){
        if(position == 1){
            this.x1 = 3;
            this.x2 = 88;
            this.y = 20;
        }
        if(position == 2){
            this.x1 = 100;
            this.x2 = 185;
            this.y = 20;
        }
        if(position == 3){
            this.x1 = 195;
            this.x2 = 245;
            this.y = 20;
        }
        if(position == 4){
            this.x1 = 70;
            this.x2 = 120;
            this.y = 2;
        }
        if(position == 5){
            this.x1 = 130;
            this.x2 = 175;
            this.y = 2;
        }
    };
    @Override
    public void dispose(){
        shapeRenderer.dispose();
    }
}
