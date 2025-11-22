package com.popoline.core.miniJeux.snakeGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.popoline.core.ScoreSystem;
import com.popoline.core.miniJeux.FinJeu;
import com.popoline.core.miniJeux.Introduction;
import com.popoline.gdx.render.paramGame.GdxIntroductionRender;

import java.util.ArrayList;
import java.util.List;

public class SnakeGame {

    private int gridWidth, gridHeight;
    private List<int[]> snake;
    private int[] food;
    private Direction direction = Direction.RIGHT;
    private boolean growing = false;
    private int level = 1;
    private int applesEaten = 0;
    private float moveTimer = 0f;
    private float moveDelay = 0.5f;
    private boolean gameOver = false;
    private boolean won = false;
    private Introduction introduction;
    private FinJeu finJeu;
    private ScoreSystem scoreSystem;

    public SnakeGame(int width, int height, ScoreSystem scoreSystem) {
        this.gridWidth = width;
        this.gridHeight = height;
        introduction = new Introduction(
            "Snake Game",
            "Bienvenue dans Snake !\n" +
                "Mangez 5 pommes pour passer au niveau suivant \n" +
                "Utilisez les flèches pour déplacer le serpent\n" +
                "\n"+
                "Appuyer sur ESPACE pour jouer\n" +
                "Appuyer sur ECHAP pour quitter",
            null
        );
        finJeu = new FinJeu(null, scoreSystem);
        initGame();

    }

    private void initGame() {
        snake = new ArrayList<>();
        snake.add(new int[]{gridWidth / 2, gridHeight / 2});
        spawnFood();
        direction = Direction.RIGHT;
        growing = false;
        level = 1;
        applesEaten = 0;
        moveTimer = 0f;
        moveDelay = 0.5f;
        gameOver = false;
        won = false;
    }

    private void spawnFood() {
        food = new int[]{MathUtils.random(gridWidth - 1), MathUtils.random(gridHeight - 1)};
    }

    public void update(float delta) {
        if (gameOver || won) {
            finJeu.affecterPoint("flemmard", 80);
            return;
        }

        moveTimer += delta;
        handleInput(); // gestion des touches

        if (moveTimer >= moveDelay) {
            moveSnake();
            moveTimer = 0f;
        }
    }

    private void handleInput() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) && direction != Direction.DOWN)
            direction = Direction.UP;
        else if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN) && direction != Direction.UP)
            direction = Direction.DOWN;
        else if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT) && direction != Direction.RIGHT)
            direction = Direction.LEFT;
        else if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT) && direction != Direction.LEFT)
            direction = Direction.RIGHT;
    }

    private void moveSnake() {
        int[] head = snake.get(0);
        int newX = head[0];
        int newY = head[1];

        switch(direction) {
            case UP: newY += 1; break;
            case DOWN: newY -= 1; break;
            case LEFT: newX -= 1; break;
            case RIGHT: newX += 1; break;
        }

        // Collision avec mur
        if (newX < 0 || newX >= gridWidth || newY < 0 || newY >= gridHeight) {
            gameOver = true;
            return;
        }

        for (int[] part : snake) {
            if (part[0] == newX && part[1] == newY) {
                gameOver = true;
                return;
            }
        }

        snake.add(0, new int[]{newX, newY});

        if (newX == food[0] && newY == food[1]) {
            growing = true;
            applesEaten++;
            if (applesEaten >= 5) {
                level++;
                applesEaten = 0;
                moveDelay *= 0.9f;
                if (level > 3) {
                    won = true;
                }
            }
            spawnFood();
        }

        if (!growing) {
            snake.remove(snake.size() - 1);
        } else {
            growing = false;
        }
    }

    public void setDirection(Direction newDir) {
        if ((this.direction == Direction.UP && newDir == Direction.DOWN) ||
            (this.direction == Direction.DOWN && newDir == Direction.UP) ||
            (this.direction == Direction.LEFT && newDir == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && newDir == Direction.LEFT)) {
            return;
        }
        this.direction = newDir;
    }

    public List<int[]> getSnake() { return snake; }
    public int[] getFood() { return food; }
    public int getLevel() { return level; }
    public int getGridWidth() { return gridWidth; }
    public int getGridHeight() { return gridHeight; }
    public int getApplesEaten() {return applesEaten; }
    public boolean isGameOver() { return gameOver; }
    public boolean isWon() { return won; }
    public Introduction getIntroduction(){
        return this.introduction;
    }
    public enum Direction { UP, DOWN, LEFT, RIGHT }
}
