package com.popoline.gdx.render;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.Input;
import com.popoline.core.miniJeux.snakeGame.SnakeGame;
import com.popoline.gdx.render.paramGame.GdxIntroductionRender;
import com.popoline.globalGraphic.render.paramGame.IntroductionRender;

public class GdxSnakeGameRender implements Screen {

    private final Game game;
    private SpriteBatch batch;
    private SnakeGame snakeGame;
    private ShapeRenderer shapeRenderer;
    private boolean showInstructions = true;
    private boolean gameOver = false;
    private IntroductionRender introductionRender;
    private Screen office;

    private Texture snakeTexture;
    private Texture foodTexture;
    private BitmapFont font;

    public GdxSnakeGameRender(Game game, Screen office) {
        this.game = game;
        this.office = office;
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        snakeGame = new SnakeGame(20, 15); // 20x15 cases
        font = new BitmapFont();
        font.getData().setScale(2f);
        font.setColor(Color.WHITE);

        snakeTexture = new Texture("maps/objets/snakeblock.png");
        foodTexture = new Texture("maps/objets/food.png");
        this.introductionRender = new GdxIntroductionRender(snakeGame.getIntroduction(),batch);
    }

    @Override
    public void show() {}

    @Override
    public void render(float delta) {
        if(snakeGame.getIntroduction().isStartGame()) {
            Gdx.gl.glClearColor(0.3f, 0.3f, 0.3f, 1f);
            Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

//            if (showInstructions) {
//                // Fond noir pour instructions
//                shapeRenderer.begin(ShapeType.Filled);
//                shapeRenderer.setColor(Color.BLACK);
//                shapeRenderer.rect(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
//                shapeRenderer.end();
//
//                font.getData().setScale(4f);
//                font.setColor(Color.WHITE);
//                String[] instructions = {
//                    "Bienvenue dans Snake !",
//                    "Mangez 5 pommes pour passer au niveau suivant",
//                    "Utilisez les flèches pour déplacer le serpent",
//                    "Appuyez sur ENTER pour commencer"
//                };
//
//                GlyphLayout layout = new GlyphLayout();
//                float totalHeight = instructions.length * 100; // approximation ligne haute
//                float startY = Gdx.graphics.getHeight() / 2f + totalHeight / 2f;
//
//                batch.begin();
//                for (String line : instructions) {
//                    layout.setText(font, line);
//                    float textWidth = layout.width;
//                    font.draw(batch, line, (Gdx.graphics.getWidth() - textWidth) / 2f, startY);
//                    startY -= 100;
//                }
//                batch.end();
//
//                if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
//                    showInstructions = false;
//                }

            if (!gameOver) {
                snakeGame.update(delta);

                float blockSizeX = Gdx.graphics.getWidth() / (float) snakeGame.getGridWidth();
                float blockSizeY = Gdx.graphics.getHeight() / (float) snakeGame.getGridHeight();
                float blockSize = Math.min(blockSizeX, blockSizeY);

                float offsetX = (Gdx.graphics.getWidth() - snakeGame.getGridWidth() * blockSize) / 2f;
                float offsetY = (Gdx.graphics.getHeight() - snakeGame.getGridHeight() * blockSize) / 2f;

                shapeRenderer.begin(ShapeType.Filled);
                shapeRenderer.setColor(0.15f, 0.15f, 0.15f, 1f);
                shapeRenderer.rect(offsetX, offsetY, snakeGame.getGridWidth() * blockSize, snakeGame.getGridHeight() * blockSize);
                shapeRenderer.end();

                batch.begin();
                for (int[] part : snakeGame.getSnake()) {
                    batch.draw(snakeTexture, offsetX + part[0] * blockSize, offsetY + part[1] * blockSize, blockSize, blockSize);
                }
                int[] food = snakeGame.getFood();
                batch.draw(foodTexture, offsetX + food[0] * blockSize, offsetY + food[1] * blockSize, blockSize, blockSize);

                font.getData().setScale(2f);
                font.setColor(Color.WHITE);
                font.draw(batch, "Niveau: " + snakeGame.getLevel(), 20, Gdx.graphics.getHeight() - 20);
                font.draw(batch, "Pommes: " + snakeGame.getApplesEaten(), 20, Gdx.graphics.getHeight() - 60);
                batch.end();

                if (snakeGame.isGameOver() || snakeGame.isWon()) {
                    gameOver = true;
                }

                shapeRenderer.begin(ShapeType.Line);
                shapeRenderer.setColor(Color.RED);
                shapeRenderer.rect(offsetX, offsetY, snakeGame.getGridWidth() * blockSize, snakeGame.getGridHeight() * blockSize);
                shapeRenderer.end();

            } else {

                batch.begin();
                String endMsg = snakeGame.isWon() ? "Vous avez gagné !" : "Game Over !";
                font.getData().setScale(2f);
                font.draw(batch, endMsg, Gdx.graphics.getWidth() / 2f - 100, Gdx.graphics.getHeight() / 2f + 20);
                font.draw(batch, "Appuyez sur ESCAPE pour revenir au bureau", Gdx.graphics.getWidth() / 2f - 180, Gdx.graphics.getHeight() / 2f - 20);
                batch.end();

                if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                    game.setScreen(new GdxOfficeRender(game));
                }
            }
        }else if (snakeGame.getIntroduction().isQuitter()) {
            game.setScreen(office);
            return;
        }else {
            introductionRender.afficherIntro();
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
        snakeTexture.dispose();
        foodTexture.dispose();
        shapeRenderer.dispose();
        font.dispose();
    }
}
