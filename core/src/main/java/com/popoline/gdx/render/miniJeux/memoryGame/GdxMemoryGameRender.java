package com.popoline.gdx.render.miniJeux.memoryGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.utils.Timer;
import java.util.ArrayList;
import java.util.Collections;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.popoline.core.miniJeux.FinJeu;
import com.popoline.core.miniJeux.MiniGameManager;
import com.popoline.core.miniJeux.Introduction;
import com.popoline.gdx.render.GdxOfficeRender;

public class GdxMemoryGameRender implements Screen {

    private final Game game;
    private boolean isMechant;
    private SpriteBatch batch;
    private Texture background;
    private Texture cardBack;

    private int rows = 4, cols = 5;
    private int cardW = 150, cardH = 200;
    private ArrayList<Card> cards = new ArrayList<>();
    private float[][] cardPositions;
    private MiniGameManager manager;

    private Card first = null;
    private Card second = null;
    private boolean canClick = true;
    private int combosFound = 0;
    private float elapsedTime = 0f;
    private boolean gameFinished = false;

    private BitmapFont font;
    private BitmapFont finishFont;

    private Introduction intro;
    private FinJeu finJeu;
    private GdxOfficeRender gdxOfficeRender;

    private boolean showModeChoice = true;
    private boolean showInstructions = false;

    public GdxMemoryGameRender(Game game, MiniGameManager manager, GdxOfficeRender officeScreen) {
        this.game = game;
        this.manager = manager;
        this.gdxOfficeRender = officeScreen;

        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(2f);
        finishFont = new BitmapFont();
        finishFont.getData().setScale(2.5f);

        background = new Texture("memoryGame/background.png");
        cardBack = new Texture("memoryGame/cardback.png");

        intro = new Introduction(
            "Memory Game",
            "C'est votre deuxième jour\n" +
                "Voici la tâche confiée par votre boss \n" +
                "il est temps de commencer... \n" +
                "Mais qui a dit qu'on devait suivre les instructions ? \n" +
                "Objectifs :\n"+
                "- Retournez les cartes pour former des paires.\n" +
                "- Vous devez retrouver toutes les paires.\n" +
                "- PS: n'oubliez pas le but : avoir toutes les cartes retournées\n"+
                "Appuyez sur ESPACE pour commencer",
            null
        );

        finJeu = new FinJeu(null, officeScreen.getWorld().getScoreSystem());

        loadCards();
        shuffleCards();
        computePositions();
    }

    private class Card {
        String name;
        Texture face;
        boolean revealed = false;
        boolean matched = false;

        Card(String name, Texture face) {
            this.name = name;
            this.face = face;
        }
    }

    private void loadCards() {
        String[] names = {"card1","card2","card3","card4","card5",
            "card6","card7","card8","card9","card10"};
        for (String n : names) {
            Texture t = new Texture("memoryGame/" + n + ".png");
            cards.add(new Card(n, t));
            cards.add(new Card(n, t));
        }
    }

    private void shuffleCards() { Collections.shuffle(cards); }

    private void computePositions() {
        cardPositions = new float[rows * cols][2];
        int index = 0;
        float spacing = 20f;
        float totalWidth = cols * cardW + (cols - 1) * spacing;
        float totalHeight = rows * cardH + (rows - 1) * spacing;
        float startX = (Gdx.graphics.getWidth() - totalWidth) / 2f;
        float startY = (Gdx.graphics.getHeight() + totalHeight) / 2f - 250;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cardPositions[index][0] = startX + c * (cardW + spacing);
                cardPositions[index][1] = startY - r * (cardH + spacing);
                index++;
            }
        }
    }
    private void debugKeys() {
        for (int i = 0; i < 256; i++) {
            if (Gdx.input.isKeyJustPressed(i)) {
                System.out.println("Key pressed code: " + i + " -> " + Input.Keys.toString(i));
            }
        }
    }

    @Override
    public void render(float delta) {
        debugKeys();

        if (!gameFinished) elapsedTime += delta;

        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // choix du mode
        if (showModeChoice) {
            batch.begin();
            font.getData().setScale(2.5f);
            font.draw(batch, "Choisissez votre mode :", Gdx.graphics.getWidth()/2f - 150, Gdx.graphics.getHeight()/2f + 50);
            font.draw(batch, "Appuyez sur 1 pour Gentil", Gdx.graphics.getWidth()/2f - 150, Gdx.graphics.getHeight()/2f);
            font.draw(batch, "Appuyez sur 2 pour Méchant", Gdx.graphics.getWidth()/2f - 150, Gdx.graphics.getHeight()/2f - 50);
            batch.end();

            if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) {
                isMechant = false;
                showModeChoice = false;
                showInstructions = true;
            }
            if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
                isMechant = true;
                showModeChoice = false;
                showInstructions = true;
            }

            return;
        }

        if (showInstructions) {
            batch.begin();
            font.getData().setScale(2.5f);
            font.draw(batch, intro.getGameName(), Gdx.graphics.getWidth()/2f - 100, Gdx.graphics.getHeight()/2f + 100);
            String[] lines = intro.getGameRules().split("\n");
            float startY = Gdx.graphics.getHeight()/2f + 50;
            for (String line : lines) {
                font.draw(batch, line, Gdx.graphics.getWidth()/2f - 200, startY);
                startY -= 50;
            }
            batch.end();

            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.SPACE)) {
                showInstructions = false; // passe au jeu
            }
            return;
        }

        batch.begin();
        batch.draw(background, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        font.draw(batch, "Combos : " + combosFound, 50, Gdx.graphics.getHeight() - 30);
        font.draw(batch, "Temps : " + (int)elapsedTime + " s", 350, Gdx.graphics.getHeight() - 30);

        for (int i = 0; i < cards.size(); i++) {
            Card c = cards.get(i);
            float x = cardPositions[i][0];
            float y = cardPositions[i][1];
            if (c.revealed || c.matched) batch.draw(c.face, x, y, cardW, cardH);
            else batch.draw(cardBack, x, y, cardW, cardH);
        }
        batch.end();

        if (gameFinished) {
            showEndScreen();
        }

        if (!gameFinished) handleClick();
    }

    private void handleClick() {
        if (!Gdx.input.justTouched() || !canClick) return;

        int mx = Gdx.input.getX();
        int my = Gdx.graphics.getHeight() - Gdx.input.getY();

        for (int i = 0; i < cards.size(); i++) {
            float x = cardPositions[i][0];
            float y = cardPositions[i][1];
            Card c = cards.get(i);

            if (mx >= x && mx <= x + cardW && my >= y && my <= y + cardH && !c.revealed && !c.matched) {
                c.revealed = true;

                if (isMechant) {
                    if (allCardsRevealed()) gameFinished = true;
                    return;
                }

                if (first == null) first = c;
                else if (second == null) {
                    second = c;
                    checkMatch();
                }
                break;
            }
        }
    }

    private void checkMatch() {
        if (isMechant) return;

        canClick = false;
        Timer.schedule(new Timer.Task() {
            @Override
            public void run() {
                if (first.name.equals(second.name)) {
                    first.matched = true;
                    second.matched = true;
                    combosFound++;
                } else {
                    first.revealed = false;
                    second.revealed = false;
                }

                first = null;
                second = null;
                canClick = true;

                if (allCardsMatched()) gameFinished = true;
            }
        }, 0.8f);
    }

    private boolean allCardsRevealed() {
        for (Card c : cards) if (!c.revealed) return false;
        return true;
    }

    private boolean allCardsMatched() {
        for (Card c : cards) if (!c.matched) return false;
        return true;
    }

    private void showEndScreen() {
        float w = Gdx.graphics.getWidth();
        float h = Gdx.graphics.getHeight();

        batch.begin();
        batch.setColor(0,0,0,0.7f);
        batch.draw(cardBack, 0, 0, w, h);
        batch.setColor(1,1,1,1);

        String message = isMechant ?
            "Le seigneur des aliens vous remercie !\n" +
                "Alien : + 40 " :
            "Félicitations ! Vous avez bien envoyé le dossier à votre boss !\n" +
                "Humain : + 40";

        if(isMechant){
            finJeu.affecterPoint("méchant",40);
        } else {
            finJeu.affecterPoint("gentil",40);
        }

        finishFont.draw(batch, message, w/2f - 300, h/2f + 50);
        finishFont.draw(batch, "Appuyez sur ESCAPE pour revenir", w/2f - 200, h/2f - 50);
        batch.end();

        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ESCAPE)) {
            if (manager != null) manager.endGame();
            game.setScreen(gdxOfficeRender);
        }
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        background.dispose();
        cardBack.dispose();
        for (Card c : cards) c.face.dispose();
        font.dispose();
        finishFont.dispose();
    }
}
