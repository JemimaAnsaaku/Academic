package characters;

import game.HorrorGame;

public class Player 
{
    private String playerName, mothersName, fathersName;
    private int health = 50, morale = 50, hitsTaken =0, fatality = 0, healthBoosts = 0, moraleBoosts = 0, moralePenalty = 0;
    private boolean alive = true, fatherAlive = true, fatherSaved = false;

    public String getPlayerName()
    {
        return this.playerName;
    }
    public void setPlayerName(String playerName)
    {
        this.playerName = playerName;
    }
    public String getMothersName()
    {
        return this.mothersName;
    }
    public void setMothersName(String mothersName)
    {
        this.mothersName = mothersName;
    }
    public String getFathersName()
    {
        return this.fathersName;
    }
    public void setFathersName(String fathersName)
    {
        this.fathersName = fathersName;
    }
    public int getHealth()
    {
        return this.health;
    }
    public void setHealth(int health)
    {
        this.health = health;
    }
    public int getMorale()
    {
        return this.morale;
    }
    public void setMorale(int morale)
    {
        this.morale = morale;
    }
    public int getHitsTaken()
    {
        return this.hitsTaken;
    }
    public void setHitsTaken(int hitsTaken)
    {
        this.hitsTaken = hitsTaken;
    }
    public int getFatality()
    {
        return this.fatality;
    }
    public void setFatality(int fatality)
    {
        this.fatality = fatality;
    }
    public int getHealthBoosts()
    {
        return this.healthBoosts;
    }
    public void setHealthBoosts(int healthBoosts)
    {
        this.healthBoosts = healthBoosts;
    }
    public int getMoraleBoosts()
    {
        return this.moraleBoosts;
    }
    public void setMoraleBoosts(int moraleBoosts)
    {
        this.moraleBoosts = moraleBoosts;
    }
    public int getMoralePenalty()
    {
        return this.moralePenalty;
    }
    public void setMoralePenalty(int moralePenalty)
    {
        this.moralePenalty = moralePenalty;
    }
    public boolean getAlive()
    {
        return this.alive;
    }
    public void setAlive(boolean alive)
    {
        this.alive = alive;
    }
    public boolean getFatherAlive()
    {
        return this.fatherAlive;
    }
    public void setFatherAlive(boolean fatherAlive)
    {
        this.fatherAlive = fatherAlive;
    }
    public boolean getFatherSaved()
    {
        return this.fatherSaved;
    }
    public void setFatherSaved(boolean fatherSaved)
    {
        this.fatherSaved = fatherSaved;
    }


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
    public void addHealth(int amount)
    {
        health += amount;
        if(health>100)
        {
            health = 100;
        }
        healthBoosts++;
        System.out.println("Health +" + amount + ": " + health);
    }
    public void addMorale(int amount)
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