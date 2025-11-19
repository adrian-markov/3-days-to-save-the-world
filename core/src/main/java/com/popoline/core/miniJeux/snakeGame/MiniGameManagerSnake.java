package com.popoline.core.miniJeux.snakeGame;

import com.badlogic.gdx.Gdx;

public class MiniGameManagerSnake {

    private SnakeGame game;

    public MiniGameManagerSnake(SnakeGame game) {
        this.game = game;
    }

    public void update(float delta) {
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.UP))
            game.setDirection(SnakeGame.Direction.UP);
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.DOWN))
            game.setDirection(SnakeGame.Direction.DOWN);
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.LEFT))
            game.setDirection(SnakeGame.Direction.LEFT);
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.RIGHT))
            game.setDirection(SnakeGame.Direction.RIGHT);

        game.update(delta);
    }
}
