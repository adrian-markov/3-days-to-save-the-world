package com.popoline.gdx.render.miniJeux.filtrageGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.popoline.core.miniJeux.filtrageGame.Affaire;
import com.popoline.globalGraphic.render.miniJeux.filtrageGame.ListObjetsRender;

import java.util.ArrayList;
import java.util.List;

public class GdxListObjetRender extends ListObjetsRender {
    ShapeRenderer shapeRenderer = new ShapeRenderer();
    private List<Affaire> affaires;
    private List<Texture> textures;
    private int padding = 10;
    private Batch batch;


    public GdxListObjetRender(List<Affaire> affaires, Batch sharedBatch) {
        this.affaires = affaires;
        this.batch = sharedBatch;
        textures = new ArrayList<>();
        for (Affaire objet : affaires) {
            try {
                textures.add(new Texture(Gdx.files.internal(objet.getImage())));
            } catch (Exception e) {
                System.err.println("Impossible de charger l'image : " + objet.getImage());
            }
        }
    }
    @Override
    public void drawObjects() {
        float x = 0;
        for (Texture texture : textures) {
            if (texture != null) {
                batch.draw(texture, x, 0);
                x += texture.getWidth() + padding;
            }
        }

    }
    @Override
    public void dispose() {
        for (Texture tex : textures) {
            tex.dispose();
        }
    }
}


