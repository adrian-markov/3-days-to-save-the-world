package com.popoline.core.objetsBureau;

import com.popoline.core.Office;

public class TableRonde extends InteractiveObject{
    public TableRonde(float x, float y) {
        super(x, y);
    }

    public void interaction(Office world) {
        world.startFiltrageGame();
    }

}
