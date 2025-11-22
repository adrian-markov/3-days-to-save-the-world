package com.popoline.gdx.render.miniJeux.snakeGame;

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
import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.snakeGame.SnakeGame;
import com.popoline.core.miniJeux.Introduction;
import com.popoline.gdx.render.GdxOfficeRender;
import com.popoline.gdx.render.paramGame.GdxIntroductionRender;
import com.popoline.globalGraphic.render.paramGame.FinJeuRender;
import com.popoline.globalGraphic.render.paramGame.IntroductionRender;
import com.popoline.core.miniJeux.FinJeu;

public class GdxSnakeGameRender implements Screen {

    private final Game game;
    private final GdxOfficeRender officeScreen; // On garde le bureau pour revenir
    private SpriteBatch batch;
    private SnakeGame snakeGame;
    private ShapeRenderer shapeRenderer;
    private boolean showInstructions = true;
    private boolean gameOver = false;
    private IntroductionRender introductionRender;
    private GdxOfficeRender office;
    private FinJeu finJeu;


    private Texture snakeTexture;
    private Texture foodTexture;
    private BitmapFont font;
    private Introduction intro;
    private FinJeuRender finJeuRender;
    private ScoreSystem scoreSystem;    public

    GdxSnakeGameRender(Game game, GdxOfficeRender officeScreen) {
        this.game = game;
        this.officeScreen = officeScreen;
        scoreSystem = officeScreen.getWorld().getScoreSystem();
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        snakeGame = new SnakeGame(20, 15, scoreSystem);
        finJeu = new FinJeu(null, officeScreen.getWorld().getScoreSystem());

        font = new BitmapFont();
        font.getData().setScale(2f);
        font.setColor(Color.WHITE);

        snakeTexture = new Texture("maps/objets/snakeblock.png");
        foodTexture = new Texture("maps/objets/food.png");

        intro = new Introduction(
            "Snake Game",
            "Vous en avez assez de travailler !!\n" +
                "Après tout qui as dit qu'on" + "ne peux pas s'amusé au travail\n"+
                "Un nouveau jeu viens de sortir le SnakeGame,\n"+
                "Objectif :\n" +
                "- Mangez 5 pommes pour passer au niveau suivant.\n" +
                "- Utilisez les flèches pour déplacer le serpent.\n" +
                "- Appuyez sur ENTER pour commencer",
            null
        );
    }

    @Override
    public void show() {}

    @Override
    public void render(float delta) {
        snakeGame.update(delta);

        Gdx.gl.glClearColor(0.3f, 0.3f, 0.3f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (showInstructions) {
            shapeRenderer.begin(ShapeType.Filled);
            shapeRenderer.setColor(Color.BLACK);
            shapeRenderer.rect(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
            shapeRenderer.end();

            batch.begin();
            font.getData().setScale(4f);
            font.setColor(Color.WHITE);

            GlyphLayout layout = new GlyphLayout();
            float startY = Gdx.graphics.getHeight() / 2f + 100;

            String[] lines = intro.getGameRules().split("\n");
            for (String line : lines) {
                layout.setText(font, line);
                font.draw(batch, line, (Gdx.graphics.getWidth() - layout.width) / 2f, startY);
                startY -= 80;
            }
            batch.end();

            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                showInstructions = false;
            }
            return;
        }

        if (!gameOver) {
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
            showEndScreen();
        }
    }

    private void showEndScreen() {
        float w = Gdx.graphics.getWidth();
        float h = Gdx.graphics.getHeight();

        shapeRenderer.begin(ShapeType.Filled);
        shapeRenderer.setColor(0, 0, 0, 0.7f);
        shapeRenderer.rect(0, 0, w, h);
        shapeRenderer.end();

        batch.begin();
        font.getData().setScale(2f);
        String message = snakeGame.isWon() ? "Vous avez gagné !" : "Game Over !";

        finJeu.affecterPoint("flemmard", 20);

        font.draw(batch, message, w / 2f - 100, h / 2f + 20);
        font.draw(batch, "Flemmard : +20", w / 2f - 100, h / 2f - 20);
        font.draw(batch, "Appuyez sur ESCAPE pour revenir au bureau", w / 2f - 180, h / 2f - 60);
        batch.end();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(officeScreen);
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
