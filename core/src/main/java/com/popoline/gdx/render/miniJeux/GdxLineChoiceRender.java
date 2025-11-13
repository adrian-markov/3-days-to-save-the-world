package com.popoline.gdx.render.miniJeux;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.globalGraphic.render.miniJeux.LineChoiceRender;

public class GdxLineChoiceRender extends LineChoiceRender {
    private float x1,y,x2;
    ShapeRenderer shapeRenderer = new ShapeRenderer();
    public GdxLineChoiceRender() {}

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
            this.x1 = 5;
            this.x2 = 95;
            this.y = 35;
        }
        else if(position == 2){
            this.x1 = 100;
            this.x2 = 195;
            this.y = 35;
        }
        else if(position == 3){
            this.x1 = 200;
            this.x2 = 395;
            this.y = 35;
        }
        else if(position == 4){
            this.x1 = 70;
            this.x2 = 125;
            this.y = 15;
        }
        else if(position == 5){
            this.x1 = 130;
            this.x2 = 225;
            this.y = 15;
        }
    };
    @Override
    public void dispose(){
        shapeRenderer.dispose();
    }
}
