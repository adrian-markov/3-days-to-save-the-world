package com.popoline.core.miniJeux.filtrageGame;

public class ChoixQuestion {
    private int position = 1;
    public void placerChoix(boolean left, boolean right) {
        if (right) {
            position+=1;
            if (position > 5) {
                position = 1;
            }
        }

        if (left) {
            position-=1;
            if (position < 1) {
                position = 5;
            }
        }
    }



    public int choisirOption(){
        return this.position;
    }

    public int getPosition(){
        return this.position;
    }
}
