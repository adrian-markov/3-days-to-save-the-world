package com.popoline.core.miniJeux.snakeGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LauncherSnakeGame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LauncherSnakeGame().showMenu());
    }

    private void showMenu() {
        JFrame frame = new JFrame("Snake Game - Menu");
        frame.setSize(640, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(Color.black);
        panel.setLayout(new BorderLayout());

        // Titre
        JLabel title = new JLabel(" SNAKE GAME ", SwingConstants.CENTER);
        title.setFont(new Font("Bookman Old Style", Font.BOLD, 28));
        title.setForeground(Color.orange);
        panel.add(title, BorderLayout.NORTH);

        // Instructions
        JTextArea instructions = new JTextArea(
            "\uD83D\uDC0D Instructions \uD83D\uDC0D :\n\n" +
                "-> Utilise les flèches du clavier pour déplacer le serpent.\n\n" +
                "-> Mange 5 pommes pour passer au niveau suivant.\n\n" +
                "-> Le serpent accélère à chaque niveau.\n\n" +
                "-> Le jeu se termine si tu te mords ou sors du cadre.\n\n" +
                " 3 niveaux au total  bonne chance \uD83D\uDE03!!"
        );
        // Paramètres visuels
        instructions.setEditable(false);
        instructions.setFont(new Font("Monospaced", Font.PLAIN, 16));
        instructions.setForeground(Color.white);
        instructions.setBackground(Color.black);
        instructions.setMargin(new Insets(20, 20, 20, 20));
        instructions.getCaret().setVisible(false);
        instructions.setHighlighter(null);
        panel.add(instructions, BorderLayout.CENTER);

        // Bouton pour lancer le jeu
        JButton startButton = new JButton("Jouer");
        startButton.setFont(new Font("Bookman Old Style", Font.BOLD, 18));
        startButton.setBackground(Color.orange);
        startButton.setForeground(Color.black);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        startButton.addActionListener(e -> {
            frame.dispose(); // ferme le menu
            startGame();     // lance le vrai jeu
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.black);
        buttonPanel.add(startButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }

    private void startGame() {
        int boardWidth = 500;
        int boardHeight = boardWidth;

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        SnakeGame snakeGame = new SnakeGame(boardWidth, boardHeight);
        frame.add(snakeGame);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        snakeGame.requestFocus();
    }
}
