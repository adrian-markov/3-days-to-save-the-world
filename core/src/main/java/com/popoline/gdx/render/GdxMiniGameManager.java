package com.popoline.gdx.render;

import com.badlogic.gdx.Game;
import com.popoline.core.miniJeux.MiniGameManager;

// Implémentation concrète
public class GdxMiniGameManager implements MiniGameManager {
    private Game game;
    private GdxOfficeRender officeScreen;

    public GdxMiniGameManager(Game game, GdxOfficeRender officeScreen) {
        this.game = game;
        this.officeScreen = officeScreen;
    }

    @Override
    public void startGame() {
        // Optionnel si tu veux faire quelque chose au démarrage
    }

    @Override
    public void endGame() {
        game.setScreen(officeScreen); // revient à l'office
    }
}
