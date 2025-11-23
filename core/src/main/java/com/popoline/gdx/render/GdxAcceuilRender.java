package com.popoline.gdx.render;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class GdxAcceuilRender {
    private Animation<TextureRegion> acceuilAnimation;
    private float stateTime;
    private Texture[] animation;
    private OrthographicCamera camera;
    private Viewport viewport;
    private static final float VIRTUAL_WIDTH = 256f;
    private static final float VIRTUAL_HEIGHT = 144f;

    public void createAcceuilAnimation() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, camera);
        viewport.apply();

        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();


        camera.position.set(VIRTUAL_WIDTH / 2f, VIRTUAL_HEIGHT / 2f, 0);
        camera.update();
        animation = new Texture[]{
            new Texture("acceuil/pixil-frame-0.png"),
            new Texture("acceuil/pixil-frame-1.png"),
            new Texture("acceuil/pixil-frame-2.png"),
            new Texture("acceuil/pixil-frame-3.png"),
            new Texture("acceuil/pixil-frame-4.png"),
            new Texture("acceuil/pixil-frame-5.png")
        };

        TextureRegion[] animationTextureRegion = new TextureRegion[animation.length];

        for (int i = 0; i < animationTextureRegion.length; i++) {
            animationTextureRegion[i] = new TextureRegion(animation[i]);
        }
        acceuilAnimation =  new Animation<>(0.1f, animationTextureRegion);
        acceuilAnimation.setPlayMode(Animation.PlayMode.LOOP);

        stateTime = 0f;
    }

    public void lancerAnimation(SpriteBatch batch, float delta) {
        stateTime += delta;

        TextureRegion frame;
        frame = acceuilAnimation.getKeyFrame(stateTime);
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        float scaleX = viewport.getWorldWidth() / frame.getRegionWidth();
        float scaleY = viewport.getWorldHeight() / frame.getRegionHeight();
        float scale = Math.min(scaleX, scaleY); // garde le ratio

        float width = frame.getRegionWidth() * scale;
        float height = frame.getRegionHeight() * scale;

        float x = (viewport.getWorldWidth() - width) / 2f;
        float y = (viewport.getWorldHeight() - height) / 2f;

        batch.draw(frame, x, y, width, height);
        batch.end();
    }

    public void disposeAnimation() {
        for (Texture texture : animation) {
            texture.dispose();
        }
    }
}
