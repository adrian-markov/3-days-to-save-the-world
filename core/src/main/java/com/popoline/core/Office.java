package com.popoline.core;

import com.popoline.globalGraphic.input.InputController;
import com.popoline.core.miniJeux.DayManager;
import com.popoline.core.objetsBureau.InteractiveObject;
import com.popoline.core.personnage.Player;

import java.util.List;

public class Office {
    private final Player player;
    private final List<InteractiveObject> objects;
    private final InputController input;
    private final DayManager dayManager = new DayManager();

    public Office(InputController input, List<InteractiveObject> objets) {
        this.objects = objets;
        this.input = input;
        this.player = new Player(50, 50);
    }

    public void update(float delta) {
        player.move(
            input.isLeftPressed(),
            input.isRightPressed(),
            input.isUpPressed(),
            input.isDownPressed(),
            delta
        );
        for (InteractiveObject objet : objects) {
            player.interact(objet, input.isEPressed());
        }
    }

    public void endDay(){
        dayManager.passDay();
        dayManager.crashDayMission();
    }
    public Player getPlayer() {
        return player;
    }
}
