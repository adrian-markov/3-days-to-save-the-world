package com.popoline;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.popoline.core.miniJeux.snakeGame.SnakeGame;
import com.popoline.gdx.render.GdxOfficeRender;
import com.popoline.gdx.render.miniJeux.filtrageGame.GdxFiltrageGameRender;
import com.popoline.gdx.render.miniJeux.virusGame.GdxVirusGameRender;
import com.popoline.gdx.render.GdxSnakeGameRender;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
    @Override
    public void create() {
        setScreen((Screen) new GdxSnakeGameRender(this, new GdxOfficeRender(this)));
    }
}
