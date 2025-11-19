package com.popoline.gdx.render;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class GdxMiniGameMenu implements Screen {

    private final Game game;
    private SpriteBatch batch;
    private BitmapFont font;

    private boolean startSnake = false;

    public GdxMiniGameMenu(Game game) {
        this.game = game;
        batch = new SpriteBatch();
        font = new BitmapFont();
    }

    @Override
    public void show() {}

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();

        if (!startSnake) {
            font.draw(batch, "Bienvenue à Snake !", 100, 400);
            font.draw(batch, "Instructions :", 100, 370);
            font.draw(batch, "- Flèches pour déplacer le serpent", 100, 340);
            font.draw(batch, "- Attrapez la nourriture", 100, 310);
            font.draw(batch, "Appuyez sur ENTER pour jouer", 100, 280);

            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ENTER)) {
                startSnake = true;
            }
        } else {
            // On remplace l'écran actuel par SnakeGameRender
            game.setScreen(new GdxSnakeGameRender(game));
        }

        batch.end();
    }

    @Override
    public void resize(int width, int height) {}
    @Override
    public void pause() {}
    @Override
    public void resume() {}
    @Override
    public void hide() {}
    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}
