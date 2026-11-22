public class Juice
{
    boolean collected = false;
    int chugged = 0;

    void drink()
    {
        collected = true;
        chugged++;
        if(HorrorGame.player.health>100)
            {
                HorrorGame.player.health = 100;
            }
            if(HorrorGame.player.morale>100)
            {
                HorrorGame.player.morale = 100;
            }
        HorrorGame.player.health += HorrorGame.superChange;
        HorrorGame.player.morale += HorrorGame.bigChange;
        HorrorGame.typeText("Glug, glug, glug, glug...");
        HorrorGame.typeText("BURP");
        HorrorGame.pause(2000);
        System.out.println("Health +50: " + HorrorGame.player.health);
        System.out.println("Morale +50: " + HorrorGame.player.morale);
        
    }
}