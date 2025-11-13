package com.popoline.core.miniJeux.filtrageGame;

public class ChoixQuestion {
    private int position = 1;
    public void placerChoix(boolean left, boolean right) {
        if (right) {
            if(position == 5){
                position = 1;
            }
            else{
                position++;
            }
        }
        if (left) {
            if(position == 1){
                position = 5;
            }else{
                position--;
            }
        }
    }


    public int choisirOption(boolean enter){
        if (enter) {
            return this.position;
        }
        return 0;
    }

    public int getPosition(){
        return this.position;
    }
}
