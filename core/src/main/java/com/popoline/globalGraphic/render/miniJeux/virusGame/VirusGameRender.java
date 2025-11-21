package com.popoline.globalGraphic.render.miniJeux.virusGame;

import com.badlogic.gdx.Screen;
import com.popoline.core.miniJeux.virusGame.VirusGame;

public abstract class VirusGameRender implements Screen {
    public void create(){};
    @Override public void resize(int width, int height) {};
    @Override public void render(float delta) {};
    @Override public void dispose() {};

    public abstract VirusGame getVirusGame();

    @Override public void show() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
}
