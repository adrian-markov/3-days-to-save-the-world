package com.popoline.core.miniJeux.memoryGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.Collections;

public class memoryGame {

    public static class Card {
        String name;
        Texture faceTexture;
        boolean isRevealed = false;
        boolean isMatched = false;

        public Card(String name, Texture faceTexture) {
            this.name = name;
            this.faceTexture = faceTexture;
        }
    }

    private ArrayList<Card> cards = new ArrayList<>();
    private Card first = null, second = null;
    private boolean canClick = true;
    private boolean isMechant = false;

    private int rows = 4, cols = 5;
    private int cardW = 120, cardH = 160;
    private float startX, startY;

    private int comboCount = 0;
    private int errorCount = 0;

    private Texture cardBack;
    private Texture background;

    public void init(boolean isMechant) {
        this.isMechant = isMechant;
        loadAssets();
        setupCards();
        shuffle();
        computePositions();
        comboCount = 0;
        errorCount = 0;
    }

    private void loadAssets() {
        background = new Texture("memoryGame/background.png");
        cardBack = new Texture("memoryGame/cardback.png");
    }

    private void setupCards() {
        cards.clear();
        String[] names = {
            "card1","card2","card3","card4","card5",
            "card6","card7","card8","card9","card10"
        };
        for(String n : names) {
            Texture t = new Texture("memoryGame/" + n + ".png");
            cards.add(new Card(n, t));
            cards.add(new Card(n, t));
        }
    }

    private void shuffle() {
        Collections.shuffle(cards);
    }

    private void computePositions() {
        float totalWidth = cols * cardW + (cols - 1) * 10;
        float totalHeight = rows * cardH + (rows - 1) * 10;
        startX = (Gdx.graphics.getWidth() - totalWidth)/2f;
        startY = (Gdx.graphics.getHeight() + totalHeight)/2f;
    }

    public void render(SpriteBatch batch) {
        for(int i = 0; i < cards.size(); i++) {
            int r = i / cols;
            int c = i % cols;
            float x = startX + c * (cardW + 10);
            float y = startY - r * (cardH + 10);

            Card card = cards.get(i);
            if(card.isRevealed || card.isMatched) {
                batch.draw(card.faceTexture, x, y, cardW, cardH);
            } else {
                batch.draw(cardBack, x, y, cardW, cardH);
            }
        }
    }

    public void update() {
        if(!Gdx.input.justTouched()) return;

        int mx = Gdx.input.getX();
        int my = Gdx.graphics.getHeight() - Gdx.input.getY();

        for(int i = 0; i < cards.size(); i++) {
            int r = i / cols;
            int c = i % cols;
            float x = startX + c * (cardW + 10);
            float y = startY - r * (cardH + 10);

            if(mx >= x && mx <= x + cardW && my >= y && my <= y + cardH) {
                selectCard(i);
            }
        }
    }

    private void selectCard(int index) {
        if(!canClick) return;

        Card card = cards.get(index);
        if(card.isMatched || card.isRevealed) return;

        card.isRevealed = true;

        if(isMechant) {
            // mode méchant : retourne toutes les cartes
            comboCount++;
            if(comboCount >= cards.size()/2) {
                System.out.println("Bien joué ! Le Seigneur des aliens vous remercie !");
            }
            return;
        }

        if(first == null) {
            first = card;
        } else if(second == null) {
            second = card;
            checkMatch();
        }
    }

    private void checkMatch() {
        canClick = false;
        Gdx.app.postRunnable(() -> {
            try { Thread.sleep(800); } catch(Exception e) {}
            if(first.name.equals(second.name)) {
                first.isMatched = true;
                second.isMatched = true;
                comboCount++;
            } else {
                first.isRevealed = false;
                second.isRevealed = false;
                errorCount++;
            }
            first = null;
            second = null;
            canClick = true;
        });
    }

    public int getComboCount() { return comboCount; }
    public int getErrorCount() { return errorCount; }
    public Texture getBackground() { return background; }

    public void dispose() {
        for(Card c : cards) c.faceTexture.dispose();
        cardBack.dispose();
        background.dispose();
    }
}
