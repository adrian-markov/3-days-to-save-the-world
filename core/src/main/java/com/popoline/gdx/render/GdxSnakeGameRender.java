package com.popoline.gdx.render;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.Input;
import com.popoline.core.miniJeux.snakeGame.SnakeGame;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class GdxSnakeGameRender implements Screen {

    private final Game game;
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private SnakeGame snakeGame;
    private boolean showInstructions = true;
    private boolean gameOver = false;

    private Texture snakeTexture;
    private Texture foodTexture;
    private BitmapFont font;

    public GdxSnakeGameRender(Game game) {
        this.game = game;
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        snakeGame = new SnakeGame(20, 15); // taille logique de la grille

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/arial.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 32; // taille texte instructions
        font = generator.generateFont(parameter);
        font.setColor(Color.WHITE);
        generator.dispose();

        snakeTexture = new Texture("maps/objets/snakeblock.png");
        foodTexture = new Texture("maps/objets/food.png");
    }

    @Override
    public void show() {}

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        int gridWidth = snakeGame.getGridWidth();
        int gridHeight = snakeGame.getGridHeight();

        int tileWidth = Gdx.graphics.getWidth() / gridWidth;
        int tileHeight = Gdx.graphics.getHeight() / gridHeight;
        int tileSize = Math.min(tileWidth, tileHeight);

        int totalWidth = gridWidth * tileSize;
        int totalHeight = gridHeight * tileSize;
        int offsetX = (Gdx.graphics.getWidth() - totalWidth) / 2;
        int offsetY = (Gdx.graphics.getHeight() - totalHeight) / 2;

        if (showInstructions) {
            String[] instructions = {
                "Bienvenue dans Snake !",
                "Mangez 5 pommes pour passer au niveau suivant",
                "Utilisez les flèches pour déplacer le serpent",
                "Appuyez sur ENTER pour commencer"
            };
            for (int i = 0; i < instructions.length; i++) {
                font.draw(batch, instructions[i],
                    Gdx.graphics.getWidth() / 2f - 250,
                    Gdx.graphics.getHeight() / 2f + 100 - i * 50);
            }

            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                showInstructions = false;
            }

        } else if (!gameOver) {
            snakeGame.update(delta);

            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            shapeRenderer.setColor(Color.WHITE);
            shapeRenderer.rect(offsetX, offsetY, totalWidth, totalHeight);
            shapeRenderer.end();

            batch.begin();
            for (int[] part : snakeGame.getSnake()) {
                batch.draw(snakeTexture, offsetX + part[0] * tileSize, offsetY + part[1] * tileSize, tileSize, tileSize);
            }
            int[] food = snakeGame.getFood();
            batch.draw(foodTexture, offsetX + food[0] * tileSize, offsetY + food[1] * tileSize, tileSize, tileSize);

            font.getData().setScale(1.2f);
            font.draw(batch, "Niveau: " + snakeGame.getLevel(), 20, Gdx.graphics.getHeight() - 20);
            font.draw(batch, "Pommes: " + snakeGame.getApplesEaten(), 20, Gdx.graphics.getHeight() - 60);
            batch.end();

            if (snakeGame.isGameOver() || snakeGame.isWon()) {
                gameOver = true;
            }

        } else {
            batch.begin();
            String endMsg = snakeGame.isWon() ? "Vous avez gagné !" : "Game Over !";
            font.draw(batch, endMsg, Gdx.graphics.getWidth() / 2f - 150, Gdx.graphics.getHeight() / 2f + 20);
            font.draw(batch, "Appuyez sur ESCAPE pour revenir au bureau", Gdx.graphics.getWidth() / 2f - 200, Gdx.graphics.getHeight() / 2f - 20);

            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                game.setScreen(new GdxOfficeRender(game));
            }
            batch.end();
        }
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
        shapeRenderer.dispose();
        snakeTexture.dispose();
        foodTexture.dispose();
        font.dispose();
    }
}
