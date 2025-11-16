package com.popoline.gdx.render.miniJeux;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.popoline.core.miniJeux.filtrageGame.Personnage;
import com.popoline.globalGraphic.render.miniJeux.PersonnageRender;

public class GdxPersonnageRender extends PersonnageRender {
    private Personnage personnage;
    private Batch batch;
    private Texture texture;
    private float x, y;
    private float targetX, targetY;
    private float speed = 300f;
    private boolean isEntering = true;
    private boolean isGoingOut = false;

    public GdxPersonnageRender(Personnage newPersonnage, Batch sharedBatch){
        this.personnage = newPersonnage;
        this.batch = sharedBatch;
        createPersonnageRender();
    }


    @Override
    public void createPersonnageRender(){
        float delta = Gdx.graphics.getDeltaTime();
        texture = new Texture(personnage.getIdentityCard().getPhoto());
        x = -texture.getWidth();
        y = 25;
        targetX = (256f - texture.getWidth()) / 2f;
        isEntering = true;
    };

    @Override
    public void render(float delta) {
        if (isEntering) {
            x += speed * delta;
            if (x >= targetX) {
                x = targetX;
                isEntering = false;
            }
        }
        if (isGoingOut) {
            if(personnage.isAcceted()) {
                targetX = 256f + texture.getWidth();
                x += speed * delta;
                if (x >= targetX) {
                    isGoingOut = false;
                }
            }
            else {
                targetX = -texture.getWidth();
                x -= speed * delta;
                if (x <= targetX) {
                    isGoingOut = false;
                }
            }
        }

        batch.draw(texture, x, y);
    }
    @Override
    public void dispose() {

        batch.dispose();
    }

    public void setIsGoingOut(boolean isGoingOut) {
        this.isGoingOut = isGoingOut;
    }

    public boolean isGoingOut() {
        return isGoingOut;
    }

    public boolean isEntering() {
        return isEntering;
    }

}
