package characters;

import game.HorrorGame;

public class Player 
{
    public String playerName, mothersName, fathersName;
    public int health = 50, morale = 50, hitsTaken =0, fatality = 0, healthBoosts = 0, moraleBoosts = 0, moralePenalty = 0;
    public boolean alive = true, fatherAlive = true;

    public void takeDamage(int amount)
    {
        health -= amount;
        if(health<0)
        {
            health = 0;
        }
        hitsTaken++;
        System.out.println("Health -" + amount + ": " + health);
    }
    public void instantDeath()
    {
        fatality = health;
        health -= fatality;
        hitsTaken++;
        System.out.println("Health -" + fatality + ": " + health);
    }
    public void getHealth(int amount)
    {
        health += amount;
        if(health>100)
        {
            health = 100;
        }
        healthBoosts++;
        System.out.println("Health +" + amount + ": " + health);
    }
    public void getMorale(int amount)
    {
        morale += amount;
        if(morale>100)
        {
            morale = 100;
        }
        moraleBoosts++;
        HorrorGame.pause(1500);
        System.out.println("Morale +" + amount + ": " + morale);
    }
    public void loseMorale(int amount)
    {
        morale -= amount;
        if(morale<0)
        {
            morale = 0;
        }
        moralePenalty++;
        HorrorGame.pause(1500);
        System.out.println("Morale -" + amount + ": " + morale);
    }
    public void moraleFatality()
    {
        fatality = morale;
        morale -= fatality;
        moralePenalty++;
        HorrorGame.pause(1500);
        System.out.println("Morale -" + fatality + ": " + morale);
    }

}