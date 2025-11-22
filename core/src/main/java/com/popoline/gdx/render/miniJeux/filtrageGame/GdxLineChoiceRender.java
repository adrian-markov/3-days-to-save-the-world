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
    private static final float VIRTUAL_WIDTH = 256f;
    private static final float VIRTUAL_HEIGHT = 144f;
    ShapeRenderer shapeRenderer = new ShapeRenderer();
    public GdxLineChoiceRender() {
        camera = new OrthographicCamera();
        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);

    }

    @Override
    public void drawLine(){
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.line(this.x1, this.y, this.x2, this.y);
        shapeRenderer.end();
        Gdx.gl.glDisable(GL20.GL_BLEND);
    };

    @Override
    public void placer(int position){
        if(position == 1){
            this.x1 = 20;
            this.x2 = 220;
            this.y = 80;
        }
        if(position == 2){
            this.x1 = 250;
            this.x2 = 460;
            this.y = 80;
        }
        if(position == 3){
            this.x1 = 500;
            this.x2 = 600;
            this.y = 80;
        }
        if(position == 4){
            this.x1 = 175;
            this.x2 = 295;
            this.y = 15;
        }
        if(position == 5){
            this.x1 = 325;
            this.x2 = 430;
            this.y = 15;
        }
    };
    @Override
    public void dispose(){
        shapeRenderer.dispose();
    }
}
