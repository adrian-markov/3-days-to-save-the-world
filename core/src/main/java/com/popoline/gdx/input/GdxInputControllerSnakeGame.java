package com.popoline.gdx.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.popoline.globalGraphic.input.InputController;

public class GdxInputControllerSnakeGame extends InputController {

    @Override
    public boolean isLeftPressed() {
        return Gdx.input.isKeyPressed(Input.Keys.LEFT);
    }

    @Override
    public boolean isRightPressed() {
        return Gdx.input.isKeyPressed(Input.Keys.RIGHT);
    }

    @Override
    public boolean isUpPressed() {
        return Gdx.input.isKeyPressed(Input.Keys.UP);
    }

    @Override
    public boolean isDownPressed() {
        return Gdx.input.isKeyPressed(Input.Keys.DOWN);
    }

    @Override
    public boolean isEnterPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.ENTER);
    }

    @Override
    public boolean isBackSpacePressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.BACKSPACE);
    }

    @Override
    public boolean isEPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.E);
    }
}
