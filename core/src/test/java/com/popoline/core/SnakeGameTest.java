package com.popoline.core.miniJeux.snakeGame;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SnakeGameTest {


    private void invokeMoveSnake(SnakeGame game) throws Exception {
        Method m = SnakeGame.class.getDeclaredMethod("moveSnake");
        m.setAccessible(true);
        m.invoke(game);
    }

    @Test
    void constructor_initialStateIsCorrect() {
        SnakeGame game = new SnakeGame(20, 15);

        assertEquals(20, game.getGridWidth());
        assertEquals(15, game.getGridHeight());
        assertEquals(1, game.getLevel());
        assertEquals(0, game.getApplesEaten());
        assertFalse(game.isGameOver());
        assertFalse(game.isWon());
        assertNotNull(game.getSnake());
        assertEquals(1, game.getSnake().size());
        assertNotNull(game.getFood());
        assertEquals(2, game.getFood().length);
        assertNotNull(game.getIntroduction());
    }

    @Test
    void setDirection_doesNotAllowOppositeDirection() throws Exception {
        SnakeGame game = new SnakeGame(10, 10);

        List<int[]> snake = game.getSnake();
        int[] head = snake.get(0);
        int startX = head[0];
        int startY = head[1];


        game.setDirection(SnakeGame.Direction.LEFT);
        invokeMoveSnake(game);

        head = snake.get(0);
        assertEquals(startX + 1, head[0]);
        assertEquals(startY, head[1]);


        game.setDirection(SnakeGame.Direction.UP);
        invokeMoveSnake(game);

        head = snake.get(0);
        assertEquals(startX + 1, head[0]);
        assertEquals(startY + 1, head[1]);
    }

    @Test
    void eatingFood_increasesApplesAndSnakeLength() throws Exception {
        SnakeGame game = new SnakeGame(10, 10);

        List<int[]> snake = game.getSnake();
        int[] head = snake.get(0);


        int targetX = head[0] + 1;
        SnakeGame.Direction dir = SnakeGame.Direction.RIGHT;
        if (targetX >= game.getGridWidth()) {
            targetX = head[0] - 1;
            dir = SnakeGame.Direction.LEFT;
        }
        int targetY = head[1];

        int[] food = game.getFood();
        food[0] = targetX;
        food[1] = targetY;

        int initialSize = snake.size();
        int applesBefore = game.getApplesEaten();

        game.setDirection(dir);
        invokeMoveSnake(game);

        assertEquals(applesBefore + 1, game.getApplesEaten());
        assertEquals(initialSize + 1, snake.size());
        assertFalse(game.isGameOver());
    }
}
