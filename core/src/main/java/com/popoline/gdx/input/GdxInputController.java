package com.popoline.gdx.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import com.popoline.globalGraphic.input.InputController;

public class GdxInputController extends InputController {
    @Override
    public boolean isLeftPressed()  {
        return Gdx.input.isKeyPressed(Input.Keys.LEFT);
    }
    @Override
    public boolean isRightPressed() {
        return Gdx.input.isKeyPressed(Input.Keys.RIGHT);
    }
    @Override
    public boolean isUpPressed()    {
        return Gdx.input.isKeyPressed(Input.Keys.UP);
    }
    @Override
    public boolean isDownPressed()  {
        return Gdx.input.isKeyPressed(Input.Keys.DOWN);
    }
    @Override
    public boolean isEPressed(){
        return Gdx.input.isKeyJustPressed(Input.Keys.E);
    }

    @Override
    public boolean isEnterPressed(){
        return Gdx.input.isKeyJustPressed(Input.Keys.ENTER);
    }

    @Override
    public boolean isSpacePressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.SPACE);
    }
    @Override
    public boolean isEchapPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE);
    }

    @Override
    public boolean isOneKeyPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.NUM_1);
    }

    @Override
    public boolean isTwoKeyPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.NUM_2);
    }
    @Override
    public boolean isThreeKeyPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.NUM_3);
    }
}
