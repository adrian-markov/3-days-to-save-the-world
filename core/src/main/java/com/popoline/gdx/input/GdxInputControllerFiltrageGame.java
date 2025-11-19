package com.popoline.gdx.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.popoline.globalGraphic.input.InputController;

public class GdxInputControllerFiltrageGame extends InputController {
    @Override
    public boolean isLeftPressed()  {
        return Gdx.input.isKeyJustPressed(Input.Keys.LEFT);
    }
    @Override
    public boolean isRightPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.RIGHT);
    }
    @Override
    public boolean isUpPressed()    {
        return Gdx.input.isKeyJustPressed(Input.Keys.UP);
    }
    @Override
    public boolean isDownPressed()  {
        return Gdx.input.isKeyJustPressed(Input.Keys.DOWN);
    }

    @Override
    public boolean isEnterPressed(){
        return Gdx.input.isKeyJustPressed(Input.Keys.ENTER);
    }

    @Override
    public boolean isBackSpacePressed(){
        return Gdx.input.isKeyJustPressed(Input.Keys.BACKSPACE);
    }
}
