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

    public GdxPersonnageRender(Personnage newPrsonnage, Batch sharedBatch){
        this.personnage = newPrsonnage;
        this.batch = sharedBatch;
        createPlayerRender();
    }

    @Override
    public void createPlayerRender(){
        float delta = Gdx.graphics.getDeltaTime();
        texture = new Texture(personnage.getIdentityCard().getPhoto());
        x = -texture.getWidth();
        y = 25;
        if (isEntering) {
            x += speed * delta;
            if (x >= targetX) {
                x = targetX;
                isEntering = false;
            }
        }
    };

    @Override
    public void render() {
        batch.draw(texture, x, y);
    }
    @Override
    public void dispose() {
        if (texture != null) texture.dispose();
    }
}
