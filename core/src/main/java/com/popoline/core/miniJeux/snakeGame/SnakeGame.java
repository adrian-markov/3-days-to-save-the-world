package com.popoline.core.miniJeux.snakeGame;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener, KeyListener {
    private class Tile {
        int x;
        int y;

        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    int boardWidth;
    int boardHeight;
    int tileSize = 25;

    //Snake
    Tile snakeHead;
    ArrayList<Tile> snakeBody;

    //Food
    Tile food;
    Random random;

    //game logic
    Timer gameLoop;
    int velocityX;
    int velocityY;
    boolean gameOver = false;

    // Levels
    int level = 1;
    int foodsEaten = 0;
    final int foodsPerLevel = 5;
    final int maxLevel = 3;

    SnakeGame(int boardWidth, int boardHeight){
        this.boardWidth =(boardWidth);
        this.boardHeight = (boardHeight);
        setPreferredSize(new Dimension(this.boardWidth,this.boardHeight));
        setBackground(Color.black);
        addKeyListener(this);
        setFocusable(true);

        snakeHead = new Tile(5,5);
        snakeBody = new ArrayList<Tile>();

        food = new Tile(10,10);
        random = new Random();
        placeFood();

        velocityX = 1;
        velocityY = 0;

        // vitesse initiale
        gameLoop = new Timer (200, this);
        gameLoop.start();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g){
        //Grid
        for (int i = 0; i < boardWidth/tileSize; i++){
            g.drawLine (i*tileSize,0,i*tileSize,boardHeight);
            g.drawLine(0, i*tileSize,boardWidth,i*tileSize);
        }

        //Food
        g.setColor(Color.green);
        g.fill3DRect(food.x*tileSize, food.y*tileSize, tileSize, tileSize, true);

        //Snake
        g.setColor(Color.white);
        g.fill3DRect(snakeHead.x*tileSize, snakeHead.y*tileSize, tileSize, tileSize, true);

        //Snake Body
        for (Tile part : snakeBody) {
            g.fill3DRect(part.x * tileSize, part.y * tileSize, tileSize, tileSize, true);
        }

        // Score & level
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.setColor(Color.white);
        if (gameOver) {
            g.setColor(Color.red);
            g.drawString("Game Over! Score: " + snakeBody.size(), tileSize, tileSize);
        }
        else if (level > maxLevel) {
            g.setColor(Color.cyan);
            g.drawString("You Win! Final Score: " + snakeBody.size(), tileSize, tileSize);
        }
        else {
            g.drawString("Score: " + snakeBody.size() + "  Level: " + level, tileSize, tileSize);
        }
    }
    public void placeFood(){
        food.x = random.nextInt(boardWidth/tileSize);
        food.y = random.nextInt(boardHeight/tileSize);
    }

    public void move() {
        if (gameOver || level > maxLevel) return;

        //eat food
        if (collision(snakeHead, food)) {
            snakeBody.add(new Tile(food.x, food.y));
            placeFood();
            foodsEaten++;

            // Vérifie si on change de niveau
            if (foodsEaten >= foodsPerLevel) {
                levelUp();
            }
        }

            //move snake body
            for (int i = snakeBody.size() - 1; i >= 0; i--) {
                Tile snakePart = snakeBody.get(i);
                if (i == 0) { //right before the head
                    snakePart.x = snakeHead.x;
                    snakePart.y = snakeHead.y;
                }
                else {
                    Tile prevSnakePart = snakeBody.get(i - 1);
                    snakePart.x = prevSnakePart.x;
                    snakePart.y = prevSnakePart.y;
                }
            }
            //move snake head
            snakeHead.x += velocityX;
            snakeHead.y += velocityY;

            // collisions
            for (Tile part : snakeBody) {
                if (collision(snakeHead, part)) {
                    gameOver = true;
                    return;
                }
            }
            // borders
            if (snakeHead.x * tileSize < 0 || snakeHead.x * tileSize > boardWidth || //passed left border or right border
                snakeHead.y * tileSize < 0 || snakeHead.y * tileSize > boardHeight) { //passed top border or bottom border
                gameOver = true;
            }
        }

    private void levelUp() {
        foodsEaten = 0;
        level++;
        if (level <= maxLevel) {
            int newDelay = Math.max(50, 150 - (level - 1) * 30); // diminue le délai à chaque niveau
            gameLoop.setDelay(newDelay);
        }
    }

    public boolean collision(Tile t1, Tile t2) {
        return t1.x == t2.x && t1.y == t2.y;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1) {
            velocityX = 0;
            velocityY = -1;
        }
        else if (e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1) {
            velocityX = 0;
            velocityY = 1;
        }
        else if (e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1) {
            velocityX = -1;
            velocityY = 0;
        }
        else if (e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1) {
            velocityX = 1;
            velocityY = 0;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
