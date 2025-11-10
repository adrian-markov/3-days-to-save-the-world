package com.popoline.globalGraphic.render;

import com.badlogic.gdx.Screen;

public abstract class OfficeRender implements Screen {
    public void createOffice(){};
    @Override public void resize(int width, int height) {};
    @Override public void render(float delta) {};
    public void drawObjects() {};
    @Override public void dispose() {};
    @Override public void show() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
}
