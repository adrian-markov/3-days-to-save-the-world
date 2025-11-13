package com.popoline.gdx.render.miniJeux;

import com.popoline.globalGraphic.render.miniJeux.ChoixQuestionRender;
import javax.swing.*;
import java.awt.*;
public class GdxQuestionRender extends ChoixQuestionRender {
    private JFrame frame;
    private JLabel question1,question2,question3,question4,question5;

    public GdxQuestionRender() {
        frame = new JFrame("FiltrageGame");
        frame.setSize(800, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.BLACK);

        question1 = new JLabel("Nom et prenom");
        question1.setBounds(10, 10, 300, 40);
        question1.setFont(new Font("Arial", Font.BOLD, 20));
        question1.setForeground(Color.WHITE);
        frame.add(question1);

        question2 = new JLabel("Carte d'identité");
        question2.setBounds(200, 10, 300, 40);
        question2.setFont(new Font("Arial", Font.BOLD, 20));
        question2.setForeground(Color.WHITE);
        frame.add(question2);

        question3 = new JLabel("Fouiller");
        question3.setBounds(400, 10, 300, 40);
        question3.setFont(new Font("Arial", Font.BOLD, 20));
        question3.setForeground(Color.WHITE);
        frame.add(question3);

        question4 = new JLabel("Accepter");
        question4.setBounds(500, 10, 300, 40);
        question4.setFont(new Font("Arial", Font.BOLD, 20));
        question4.setForeground(Color.WHITE);
        frame.add(question4);

        question5 = new JLabel("Refuser");
        question5.setBounds(600, 10, 300, 40);
        question5.setFont(new Font("Arial", Font.BOLD, 20));
        question5.setForeground(Color.WHITE);
        frame.add(question5);
        frame.setVisible(true);
    }

    public static void main(String[] args) throws InterruptedException {
        GdxQuestionRender jeu = new GdxQuestionRender();
    }
}

