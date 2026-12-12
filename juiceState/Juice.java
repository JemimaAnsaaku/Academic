package juiceState;

import game.HorrorGame;
import statechange.StateChanges;

public class Juice
{
    static StateChanges stateChanges = new StateChanges();
    private boolean collected = false;
    private int chugged = 0;

    public boolean getCollected()
    {
        return this.collected;
    }
    public void setCollected(boolean collected)
    {
        this.collected = collected;
    }
    public int getChugged()
    {
        return this.chugged;
    }
    public void setChugged(int chugged)
    {
        this.chugged = chugged;
    }
    public void drink()
    {
        collected = true;
        chugged++;
        HorrorGame.typeText("Glug, glug, glug, glug...");
        HorrorGame.typeText("BURP");
        HorrorGame.pause(2000);
        HorrorGame.player.addHealth(stateChanges.getSuperChange());
        HorrorGame.player.addMorale(stateChanges.getBigChange());
        
    }
}