import java.util.Scanner;
import java.util.Random;
public class HorrorGame
{
    static Scanner scanner = new Scanner(System.in);
    static String playerName, mothersName;
    static int health = 50, morale = 50, hitsTaken =0, juiceChug = 0;
    static boolean alive = true, juiceCollected = false, fatherAlive = true;
    static final int tinyChange =5, smallChange = 10, bigChange = 25, superChange = 50;
    static String[] demons = {"Decay Face", "Sir Fluffykins", "The Mimic"};
    public static void main(String[] args)
    {

        introduction();

        if(alive == true)
        {
            breakfast();
        }
        if(alive == true)
        {
            juice();
        }
        if(alive == true)
        {
            theHallway();
        }
        if(alive == true)
        {
            theMimic();
        }
        if(alive==true)
        {
            sirFluffykins();
        }
        if(alive == true)
        {
            decayFace();
        }
        if(alive == true)
        {
            winnerWinner();
        }
        scanner.close();
        
    } 
    public static void introduction()
    {

        typeText("Who dares ENTER here?");
        typeText("What do they call you?");
        playerName = scanner.nextLine();

        typeText("You shouldn't be here, " + playerName);
        
        typeText("What is Mother's real name?");
        mothersName = scanner.nextLine();
        
        typeText(mothersName + " isn't feeling like herself...");
        typeText("Don't say I didn't warn you...");

    }
    public static void breakfast()
    {
        typeText("Breakfast smells delicious as ever");
        typeText("You rush downstairs to join your parents in the kitchen");
        typeText("Father is sat at the table, Mother faces away from the both of you, tending to the stove");
        pause(1500);
        System.out.println("PRESS 1 to greet Mother or PRESS 2 to greet Father");
        int userChoice = Integer.parseInt(scanner.nextLine());
        while(userChoice<1 || userChoice>2)
        {
            typeText("Nice try, " + playerName + ", but you must follow the rules");
            pause(1500);
            System.out.println("PRESS 1 to greet Mother or 2 to greet Father");
            userChoice = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice==1)
        {
            typeText("Mother throws a kitchen knife at you, giving you a nasty gash on your arm");
            typeText("Mother: Sorry, " + playerName + ", the knife slipped from my hands... HAHAHAHHAHAHA");
            health -= bigChange;
            morale -= smallChange;
            pause(1500);
            System.out.println("Morale -10: " + morale);
            System.out.println("Health -25: " + health);
            hitsTaken++;
        }
        else if(userChoice==2)
        {
            typeText("Father gives you a small, worried smile");
            typeText("You've always loved Father's smile, " + playerName);
            morale += smallChange;
            pause(1500);
            System.out.println("morale +10: " + morale);
        }
    }
    public static void juice()
    {
        typeText("As you take a seat next to Father, you realise that you are thirsty. Juice sounds good");
        pause(1500);
        System.out.println("PRESS 1 to ask Father for juice or PRESS 2 to ask Mother");
        int userChoice1 = Integer.parseInt(scanner.nextLine());
        while(userChoice1<1 || userChoice1>2)
        {
            typeText("Don't be shy, " + playerName + ", choose a parent to fetch you juice");
            pause(1500);
            System.out.println("ENTER 1 to ask Father for juice or ENTER 2 to ask Mother");
            userChoice1 = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice1 == 1)
        {
            typeText("Father nods, then rises from his seat");
            typeText("Mother slams her spatula hard on the counter");
            typeText("Father jumps, then quickly sits back down");
            morale -= bigChange;
            typeText("You feel terrible for father");
            pause(1500);
            System.out.println("morale -25: " + morale);
            pause(1000);
            System.out.println("What will you do, " +playerName + "? ENTER 1 to defend Father or ENTER 2 to tell Father to defend himself");
            int userChoice2 = Integer.parseInt(scanner.nextLine());
            while(userChoice2 < 1 || userChoice2 > 2)
            {
                typeText("Ah ah ah, that was not a valid option");
                pause(1500);
                System.out.println("What will you do, " +playerName + "? ENTER 1 to defend Father or ENTER 2 to tell Father to defend himself");
                userChoice2 = Integer.parseInt(scanner.nextLine());
            }
            if(userChoice2 == 1)
            {
                typeText("You tell Mother that she is acting like a real meanie");
                typeText("Mother's head twists 180 degrees to stare at you directly");
                typeText("Mother: " + playerName + ", that is no way to speak to Mother, apologise at once");
                pause(1500);
                System.out.println("ENTER 1 to refuse or ENTER 2 to apologise");
                int userChoice3 = Integer.parseInt(scanner.nextLine());
                while(userChoice3 < 1 || userChoice3 > 2 )
                {
                    typeText("Mother is waiting for a valid reply");
                    pause(1500);
                    System.out.println("ENTER 1 to double down or ENTER 2 to apologise");
                    userChoice3 = Integer.parseInt(scanner.nextLine());
                }
                if(userChoice3 == 1)
                {
                    typeText("You tell Mother that she is acting crazy");
                    typeText("Mother smiles, revealing razor sharp teeth");
                    typeText("She lunges at you...");
                    health = 0;
                    hitsTaken++;
                    if(death()) return;
                }
                else if(userChoice3 == 2)
                {
                    typeText("You apologise quickly");
                    typeText("Mother: Get out of my sight, you do not want me to catch you");
                    pause(1500);
                    System.out.println("RUN");
                }
            }
            else if(userChoice2==2)
                {
                    typeText("You tell Father to stop being such a wuss, he nods shakily");
                    typeText("Father: " + mothersName + ", I don't know what has gotten into you but this is unacceptable-");
                    typeText("Before Father can finish his sentence, Mother lunges and swallows him whole");
                    typeText(playerName + ": DAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD...");
                    typeText("Its all your fault" + playerName + "...");
                    morale = 0;
                    pause(1500);
                    System.out.println("Morale -50: " + morale);
                    pause(1000);
                    System.out.println("RUN!");
                    fatherAlive = false;
                }
            }
        else if(userChoice1 == 2)
        {
            typeText("You quietly ask Mother for cup of orange juice");
            typeText("Mother: Come and fetch it yourself, " + playerName);
            typeText("You nervously walk toward the fridge and open the door");
            typeText("Out of nowhere, Mother slams the door shut on your arm. You writhe in pain");
            health -= bigChange;
            pause(1500);
            System.out.println("OUCH OUCH OUCH! Health -25: " + health);
            hitsTaken++;
            if(death()) return;
            pause(1500);
            System.out.println("What now? ENTER 1 to ask Father for help or ENTER 2 to FIGHT BACK");
            int userChoice4 = Integer.parseInt(scanner.nextLine());
            while(userChoice4 <1 || userChoice4 > 2)
            {
                typeText("You must select a valid option, your life depends on it");
                pause(1500);
                System.out.println("What now? PRESS 1 to ask Father for help or PRESS 2 to FIGHT BACK");
                userChoice4 = Integer.parseInt(scanner.nextLine());
            }
            if(userChoice4 == 1)
            {
                typeText("You scream for Father to help you");
                typeText("Father stays silent in his seat, petrified");
                pause(1500);
                typeText("Mother lunges towards you and breaks your neck");
                health = 0;
                hitsTaken++;
                death();
            }
            else if(userChoice4 ==2 && morale<50)
            {
                typeText("I'm sorry, " + playerName + ", but you do not have enough morale to fight back!");
                pause(1500);
                typeText("Mother doesn't hesitate like you do");
                health = 0;
                hitsTaken++;
                if(death()) return;
            }
            else if(userChoice4 == 2 && morale>=50)
            {
                typeText("You karate chop Mother in the neck! She hisses...");
                typeText("With your final piece of strength you peel the fridge door open.");
                pause(1500);
                System.out.println("JUICE! " + playerName + ", quick! Grab? YES or NO?");
                String userChoice5 = scanner.nextLine();
                while(!userChoice5.equalsIgnoreCase("YES") && !userChoice5.equalsIgnoreCase("no"))
                {
                    typeText("Come on " + playerName + "! Are you going to grab the juice or not?");
                    pause(1000);
                    System.out.println("ENTER YES or NO");
                    userChoice5 = scanner.nextLine();
                }
                if(userChoice5.equalsIgnoreCase("YES"))
                {
                    health += superChange;
                    typeText("It tastes like Heaven. You needed that, " + playerName);
                    pause(1000);
                    System.out.println("Health +50: " + health);
                    juiceCollected = true;
                    juiceChug++;
                }
                else if(userChoice5.equalsIgnoreCase("NO"))
                {
                    typeText("You were too chicken to simply grab it, " + playerName + "! Now you're too thirsty to fight back. Just run!");
                    morale -= bigChange;
                    pause(1000);
                    System.out.println("Morale " + morale);
                }
            }
        }
    }
    public static void theHallway()
    {
        typeText("The hallway is pitch black, but you still see figures moving in the darkness... ");
        if(juiceCollected)
        {
            typeText( playerName + " remember the delicious juice you stole from the fridge? Chug back that sugary liquid courage!");
            typeText(playerName + ": Glug, glug, glug");
            juiceChug++;
            health += superChange;
            morale += bigChange;
            pause(1500);
            System.out.println("Health + 50 " + health);
            System.out.println("Morale +25: " + morale);
            typeText("You're totally pumped to kick some demon butt! Lets go!");
        }
        else
        {
            typeText("Your throat feels scratchy and your blood sugar is low. If only you had grabbed the delicious juice!");
        }
            typeText("Leg it, " + playerName + "! Demon's are lurking, and it isn't just Mother!");
            typeText("You sprint down the hallway as shadows claw at you from the walls...");
            Random random = new Random();
            String[] flyingObjects = {"a shattered family portrait", "a football", "A pair of furry slippers", "A hammer"};
            for(int i=0; i< flyingObjects.length;i++)
            {
                typeText("Watch out " + playerName + ", flying objects are coming at you at FULL SPEED");
                pause(1500);
                System.out.println("PRESS 1 to DUCK or PRESS 2 to DODGE sideways");
                int hitOrMiss = Integer.parseInt(scanner.nextLine());
                while(hitOrMiss<1 || hitOrMiss>2)
                {
                    typeText("No time to freeze " + playerName + "! PRESS 1 to DUCK or PRESS 2 to DODGE");
                    hitOrMiss = Integer.parseInt(scanner.nextLine());
                }
                int hitChance = random.nextInt(10);
                switch(hitChance)
                {
                    case 1:
                    case 4:
                    case 7:
                        typeText("Get a move on couch potato, " + flyingObjects[i] + " nearly gives you a concussion!");
                        health -= tinyChange;
                        pause(1500);
                        System.out.println("Aww man! Health -5: " + health);
                        hitsTaken++;
                        if(death()) return;
                        break;
                
                case 0:
                case 2:
                case 8:
                    pause(1500);
                    typeText("Clean dodge, " + playerName + "! That's got you feeling energised. Bring it on invisible demons!");
                    health += bigChange;
                    morale += bigChange;
                    pause(1500);
                    System.out.println("Health +25: " + health);
                    System.out.println("Morale +25: " + morale);
                    break;
                default:
                    pause(1500);
                    typeText("Nice reflexes, " + playerName + "! That was a near miss... phewww");
                }
    
            }
        System.out.println("You made it, " + playerName + " But the devilish vibes are still far from over...");
    }
    public static void theMimic()
    {
            if(fatherAlive == false)
            {
                typeText("You see someone hurt on the floor. It's Father! It's a miracle!");
                pause(1500);
                System.out.println("PRESS 1 to help Father, or PRESS 2 to leave him to his fate");
                int userChoice7 = Integer.parseInt(scanner.nextLine());
                while(userChoice7<1 || userChoice7 > 2)
                {
                    typeText(playerName + " I know that it's hard, but you must choose!");
                    pause(1000);
                    System.out.println("PRESS 1 to help Father, or PRESS 2 to leave him to his fate");
                    userChoice7 = Integer.parseInt(scanner.nextLine());
                }
                if(userChoice7 == 1)
                {
                    typeText(playerName + ": Father, come on, lets go, we don't have time");
                    typeText("As soon as you touch him, he transforms into the grotesque " + demons[2] + " demon and takes a large chunk out of your arm!");
                    morale = 0;
                    health -= bigChange;
                    hitsTaken++;
                    if(death()) return;
                    typeText("You don't know what hurts more, your arm or losing Father, but you must keep going.");
                    typeText("You hear a creepy cat-like purr further ahead");
                    pause(1500);
                    System.out.println("Health -25: " + health);
                    System.out.println("Morale: " + morale);
                }
                else if(userChoice7 == 2)
                {
                    pause(1500);
                    typeText("Well done, " + playerName + "You remembered that Mother already ate Father whole");
                    typeText("You hear a low-pitched purr further ahead");
                    morale += bigChange;
                }
            }
            
    }            
    public static void sirFluffykins()
    {
            typeText(demons[1] + ", a bright pink fluffy demon, trips you over as you run past him");
            typeText(demons[1] + ": Aha, got you! You can't escape the Great " + demons[1] + "!");
            health -= tinyChange;
            pause(1500);
            System.out.println("Ouch! Health -5: " + health);
            hitsTaken++;
            if(death()) return;
            typeText("He's got you " + playerName + " Should you TICKLE him or DISTRACT him?");
            String userChoice8 = scanner.nextLine();
            while(!userChoice8.equalsIgnoreCase("tickle") && !userChoice8.equalsIgnoreCase("distract"))
            {
                typeText(demons[1] + " is licking his lips, watching you hungrily... Check your spelling and make a choice, " + playerName);
                pause(1500);
                System.out.println("ENTER TICKLE or DISTRACT to proceed");
                userChoice8 = scanner.nextLine();
            }
            if(userChoice8.equalsIgnoreCase("tickle"))
            {
                typeText("You tickle " + demons[1] + "right underneath his bright pink furry pits");
                typeText(demons[1] + ": HAHAHAHAHAH No- WAIT - Stop that, I say! HAHAHAHA Don't you know who I am?");
                typeText(demons[1] + " was in such hysterical laughter, that he didn't notice you run away!");
                pause(1500);
                System.out.println("You see the EXIT door!");
            }
            else if(userChoice8.equalsIgnoreCase("distract"))
            {
                typeText(playerName + ": Look over there, the person playing this game is about to close the console!");
                typeText("Wait, not yet! You didn't even let me finish my evil monologue first!");
                typeText("You take the chance while " + demons[1] + " is distracted and leg it");
                pause(1500);
                System.out.println("The EXIT door is right ahead");
            }
    }
    public static void decayFace()
    {
        typeText("But a beautiful woman approaches you first. She is wearing a wooly scarf that covers her mouth");
        typeText("Beautiful Woman: Please excuse my scarf, I am just so cold");
        pause(1500);
        typeText(playerName + ": We should't be here, we have to go!");
        pause(1500);
        typeText("Beautiful Woman: Wait," + playerName + ", before we leave, please tell me, do I look pretty?");
        pause(1000);
        typeText("Wait a minute... How did she know your name...");
        pause(3000);
        System.out.println("PRESS 1 to tell the woman that she is pretty, or PRESS 2 to keep running");
        int userChoice9 = Integer.parseInt(scanner.nextLine());
        while(userChoice9<1 || userChoice9>2)
        {
            typeText("Don't keep the Lady waiting, " +playerName);
            pause(1500);
            System.out.println("PRESS 1 to tell the woman that she is pretty, or PRESS 2 to ignore her");
            userChoice9 = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice9 == 1)
        {
            typeText("The Beautiful Woman rips off her scarf to reveal a slashed, gory smile... ");
            typeText("This is no ordinary woman... that's- thats- " + demons[0] + "!");
            pause(1500);
            typeText(demons[0] + " rips your heart out of your body and eats it right in front of you!");
            health = 0;
            hitsTaken++;
            pause(1500);
            if(death()) return;
        }
        else if(userChoice9 == 2)
        {
            typeText( playerName + ": Something's fishy, and it isn't just your breath!");
            typeText("Your suspicions are right! That beautiful woman is actually " + demons[0] + "!!!");
            typeText("You shove the demon aside with all of your strength and leap through the front door");
            pause(1500);
            winnerWinner();
        }
    }
    public static void winnerWinner()
    {
        typeText("You fall onto the grass in your garden, with a big THUD");
        typeText(demons[1] + ", " + demons[2] + ", " + demons[0] + " and Mother all smile and wave before the front door slams shut and your house burns down to a crisp");
        typeText("Though you are sad that Father didn't make it, at least you're still living and breathing, " + playerName + ".");
        typeText("You'll probably need a lot of therapy though...");
        pause(1000);
        System.out.println("Congratulations... I think?");
        System.out.println("========================================================================");
        System.out.println("                              WINNING STATS                             ");
        System.out.println("========================================================================");
        System.out.println("                                Health: " + health);
        System.out.println("                              Morale: " + morale);
        System.out.println("                            Hits taken: " + hitsTaken);
        System.out.println("                        No. of juices chugged: " + juiceChug);
        System.out.println("                          Juice collected?: " + juiceCollected);
        System.out.println("========================================================================");
    }
    // This method is to insert a typewriter effect for the program resembling arcade-style horror text
    public static void typeText(String message)
    {
        try
        {
            for(int i=0; i< message.length(); i++)
            {
                System.out.print(message.charAt(i));
                Thread.sleep(35); // Speed in milliseconds 
            }
            System.out.println(); // instructs java to move to the next line once it is finished.
        }
        catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
    }
    public static void pause(int milliseconds)
    {
        try
        {
            Thread.sleep(milliseconds);
        }
        catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
    }
    public static boolean death()
    {
        if(health <=0)
        {
            typeText(playerName + ", stay with me...");
            typeText(playerName + "...?");
            pause(1500);
            System.out.println("GAME OVER");
            System.out.println("====================================================");
            System.out.println("                   AUTOPSY REPORT                   ");
            System.out.println("====================================================");
            System.out.println("                    Health: " +health);
            System.out.println("                    Morale: " + morale);
            System.out.println("                  Hits taken: " + hitsTaken);
            System.out.println("              No. of juices chugged: " + juiceChug);
            System.out.println("                 Juice collected?: " + juiceCollected);
            System.out.println("====================================================");
            alive = false;
            return true;
        }
        return false;
    }

}
