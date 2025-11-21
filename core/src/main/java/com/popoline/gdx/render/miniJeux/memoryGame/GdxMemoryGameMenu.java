package com.popoline.gdx.render.miniJeux.memoryGame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Color;
import com.popoline.core.miniJeux.MiniGameManager;

public class GdxMemoryGameMenu implements Screen {

    private final Game game;
    private final MiniGameManager manager;
    private SpriteBatch batch;
    private BitmapFont font;

    private boolean showInstructions = true; // étape instructions
    private boolean chooseMode = false;
    private boolean startGame = false;
    private boolean modeMechant = false; // Gentil par défaut

    public GdxMemoryGameMenu(Game game, MiniGameManager manager) {
        this.game = game;
        this.manager = manager;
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

        if (showInstructions) {
            // Affichage des instructions
            font.getData().setScale(2f);
            font.setColor(Color.WHITE);
            font.draw(batch, "Bienvenue au Memory Game !", 100, Gdx.graphics.getHeight() - 100);
            font.getData().setScale(1.5f);
            font.draw(batch, "Instructions :", 100, Gdx.graphics.getHeight() - 160);
            font.draw(batch, "- Retournez deux cartes pour trouver les paires", 100, Gdx.graphics.getHeight() - 200);
            font.draw(batch, "- Mode Gentil : memory classique", 100, Gdx.graphics.getHeight() - 230);
            font.draw(batch, "- Mode Méchant : toutes les cartes peuvent être retournées", 100, Gdx.graphics.getHeight() - 260);
            font.draw(batch, "Appuyez sur ENTER pour continuer", 100, Gdx.graphics.getHeight() - 320);

            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ENTER)) {
                showInstructions = false;
                chooseMode = true;
            }

        } else if (chooseMode) {
            // Affichage du choix du mode
            font.getData().setScale(2f);
            font.setColor(Color.WHITE);
            font.draw(batch, "Choisissez le mode :", 100, Gdx.graphics.getHeight() - 100);
            font.draw(batch, "1. Gentil", 100, Gdx.graphics.getHeight() - 160);
            font.draw(batch, "2. Méchant", 100, Gdx.graphics.getHeight() - 200);

            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.NUM_1)) {
                modeMechant = false;
                chooseMode = false;
                startGame = true;
            } else if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.NUM_2)) {
                modeMechant = true;
                chooseMode = false;
                startGame = true;
            }

        } else if (startGame) {
            // Lancer le vrai Memory Game avec le manager
            game.setScreen(new GdxMemoryGameRender(game, modeMechant, manager));
        }

        batch.end();
    }

    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}
