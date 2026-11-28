package juiceState;

import game.HorrorGame;

public class Juice
{
    public boolean collected = false;
    public int chugged = 0;

    public void drink()
    {
        collected = true;
        chugged++;
        HorrorGame.typeText("Glug, glug, glug, glug...");
        HorrorGame.typeText("BURP");
        HorrorGame.pause(2000);
        HorrorGame.player.getHealth(HorrorGame.superChange);
        HorrorGame.player.getMorale(HorrorGame.bigChange);
        
    }
}