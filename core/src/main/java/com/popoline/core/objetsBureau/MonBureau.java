package com.popoline.core.objetsBureau;

import com.popoline.core.Office;

public class MonBureau extends InteractiveObject {
    public MonBureau(float x, float y) {
        super(x, y);
        message = "Voici mon bureau";
    }
    @Override
    public void interaction(Office world) {
        world.startInteraction(message);
    }
}
