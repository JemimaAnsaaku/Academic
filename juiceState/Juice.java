package juiceState;

import game.HorrorGame;
import statechange.StateChanges;

/*
Handles juice collection, chug tracking and the stat boost when the player drinks it. It also
uses StateChanges tiers so health and morale gain stay consistent with other game events.
*/
public class Juice
{
    // shares values for standard health and morale adjustments.
    static StateChanges stateChanges = new StateChanges();
    // Tracks whether the player has picked up or found the juice.
    private boolean collected = false;

    private int chugged = 0;
    // returns whether the juice has been collected.
    public boolean getCollected()
    {
        return this.collected;
    }
    // updates whether the juice has been collected.
    public void setCollected(boolean collected)
    {
        this.collected = collected;
    }
    // returns how many times the juice has been chugged
    public int getChugged()
    {
        return this.chugged;
    }
    // updates how many times the juice has been chugged.
    public void setChugged(int chugged)
    {
        this.chugged = chugged;
    }
    /*  Plays the drinking sequence, updates counters and boosts the players
    health and morale.
    */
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