package com.popoline.gdx.render;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import com.popoline.core.personnage.Player;
import com.popoline.globalGraphic.render.PlayerRender;

public class GdxPlayerRender extends PlayerRender {
    private Player player;
    private Animation<TextureRegion> walkRightAnimation;
    private Animation<TextureRegion> walkLeftAnimation;
    private float stateTime;
    private Texture[] walkRight;
    private Texture[] walkLeft;
    private TextureRegion idleRight;
    private TextureRegion idleLeft;

    private float width, height;

    public GdxPlayerRender(Player player) {
       createPlayerRender(player);
    }

    @Override
    public void createPlayerRender(Player player) {
        this.player = player;
        walkRight = new Texture[]{
            new Texture("maps/objets/animationPlayer/Right/walk1.png"),
            new Texture("maps/objets/animationPlayer/Right/walk2.png"),
            new Texture("maps/objets/animationPlayer/Right/walk3.png"),
            new Texture("maps/objets/animationPlayer/Right/walk4.png"),
        };
        walkLeft = new Texture[]{
            new Texture("maps/objets/animationPlayer/Left/walk1.png"),
            new Texture("maps/objets/animationPlayer/Left/walk2.png"),
            new Texture("maps/objets/animationPlayer/Left/walk3.png"),
            new Texture("maps/objets/animationPlayer/Left/walk4.png"),
        };
        this.height = walkLeft[0].getHeight();
        this.width = walkLeft[0].getWidth();

        TextureRegion[] framesRight = new TextureRegion[walkRight.length];
        TextureRegion[] framesLeft = new TextureRegion[walkLeft.length];
        for (int i = 0; i < walkRight.length; i++) {
            framesRight[i] = new TextureRegion(walkRight[i]);
            framesLeft[i] = new TextureRegion(walkLeft[i]);
        }
        walkRightAnimation = new Animation<>(0.1f, framesRight);
        walkLeftAnimation = new Animation<>(0.1f, framesLeft);
        idleRight = framesRight[0];
        idleLeft = framesLeft[0];
        stateTime = 0f;
    }

    @Override
    public void render(SpriteBatch batch, float delta) {
        stateTime += delta;

        TextureRegion frame;

        if (player.isMoving()) {
            frame = player.isFacingRight()
                ? walkRightAnimation.getKeyFrame(stateTime, true)
                : walkLeftAnimation.getKeyFrame(stateTime, true);
        } else {
            frame = player.isFacingRight() ? idleRight : idleLeft;
        }
        batch.draw(frame, player.getX(), player.getY());
    }

    @Override
    public void dispose() {
        for (Texture t : walkRight) t.dispose();
        for (Texture t : walkLeft) t.dispose();
    }
    @Override
    public float getHeight() {
        return height;
    }
    @Override
    public float getWidth() {
        return width;
    }
}
