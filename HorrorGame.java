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

        System.out.println("Who dares enter here?");
        System.out.println("What do they call you?");
        playerName = scanner.nextLine();

        System.out.println("You shouldn't be here, " + playerName);
        
        System.out.println("What is Mother's real name?");
        mothersName = scanner.nextLine();
        
        System.out.println(mothersName + " isn't feeling like herself...");
        System.out.println("Don't say I didn't warn you...");

    }
    public static void breakfast()
    {
        System.out.println("Breakfast smells delicious as ever");
        System.out.println("You rush downstairs to join your parents in the kitchen");
        System.out.println("Father is sat at the table, Mother faces away from the both of you, tending to the stove");
        System.out.println("Press 1 to greet Mother or press 2 to greet Father");
        int userChoice = Integer.parseInt(scanner.nextLine());
        while(userChoice<1 || userChoice>2)
        {
            System.out.println("Nice try, " + playerName + ", but you must follow the rules");
            System.out.println("Press 1 to greet Mother or 2 to greet Father");
            userChoice = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice==1)
        {
            System.out.println("Mother throws a kitchen knife at you, giving you a nasty gash on your arm");
            System.out.println("Mother: Sorry, " + playerName + ", the knife slipped from my hands... HAHAHAHHAHAHA");
            health -= bigChange;
            morale -= smallChange;
            System.out.println("Morale -10: " + morale);
            System.out.println("Health -25: " + health);
            hitsTaken++;
        }
        else if(userChoice==2)
        {
            System.out.println("Father gives you a small, worried smile");
            System.out.println( "You've always loved Father's smile, " + playerName);
            morale += smallChange;
            System.out.println("morale +10: " + morale);
        }
    }
    public static void juice()
    {
        System.out.println("As you take a seat next to Father, you realise that you are thirsty. Juice sounds good");
        System.out.println("Press 1 to ask Father for juice or press 2 to ask Mother");
        int userChoice1 = Integer.parseInt(scanner.nextLine());
        while(userChoice1<1 || userChoice1>2)
        {
            System.out.println("Don't be shy, " + playerName + ", choose a parent to fetch you juice");
            System.out.println("Enter 1 to ask Father for juice or enter 2 to ask Mother");
            userChoice1 = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice1 == 1)
        {
            System.out.println("Father nods, then rises from his seat");
            System.out.println("Mother slams her spatula hard on the counter");
            System.out.println("Father jumps, then quickly sits back down");
            morale -= bigChange;
            System.out.println("You feel terrible for father");
            System.out.println("morale -25:" + morale);
            System.out.println("What will you do, " +playerName + "? Enter 1 to defend Father or enter 2 to tell Father to defend himself");
            int userChoice2 = Integer.parseInt(scanner.nextLine());
            while(userChoice2 < 1 || userChoice2 > 2)
            {
                System.out.println("Ah ah ah, that was not a valid option");
                System.out.println("What will you do, " +playerName + "? Enter 1 to defend Father or enter 2 to tell Father to defend himself");
                userChoice2 = Integer.parseInt(scanner.nextLine());
            }
            if(userChoice2 == 1)
            {
                System.out.println("You tell Mother that she is acting like a real meanie");
                System.out.println("Mother's head twists 180 degrees to stare at you directly");
                System.out.println("Mother: " + playerName + ", that is no way to speak to Mother, apologise at once");
                System.out.println("Enter 1 to refuse or enter 2 to apologise");
                int userChoice3 = Integer.parseInt(scanner.nextLine());
                while(userChoice3 < 1 || userChoice3 > 2 )
                {
                    System.out.println("Mother is waiting for a valid reply");
                    System.out.println("Enter 1 to double down or enter 2 to apologise");
                    userChoice3 = Integer.parseInt(scanner.nextLine());
                }
                if(userChoice3 == 1)
                {
                    System.out.println("You tell Mother that she is acting crazy");
                    System.out.println("Mother smiles, revealing razor sharp teeth");
                    System.out.println("Mother lunges at you");
                    health = 0;
                    hitsTaken++;
                    if(death()) return;
                }
                else if(userChoice3 == 2)
                {
                    System.out.println("You apologise quickly");
                    System.out.println("Mother: Get out of my sight, you do not want me to catch you");
                    System.out.println("RUUUN");
                }
            }
            else if(userChoice2==2)
                {
                    System.out.println("You tell Father to stop being such a wuss, he nods shakily");
                    System.out.println("Father: " + mothersName + ", I don't know what has gotten into you but this is unacceptable-");
                    System.out.println("Before Father can finish his sentence, Mother lunges and swallows him whole");
                    System.out.println(playerName + ": DAAAAAAAAAAAD...");
                    System.out.println("Its all your fault" + playerName + "...");
                    morale = 0;
                    System.out.println("Morale -50: " + morale);
                    System.out.println("RUN!");
                    fatherAlive = false;
                }
            }
        else if(userChoice1 == 2)
        {
            System.out.println("You quietly ask Mother for cup of orange juice");
            System.out.println("Mother: Come and fetch it yourself, " + playerName);
            System.out.println("You nervously walk toward the fridge and open the door");
            System.out.println("Out of nowhere, Mother slams the door shut on your arm. You writhe in pain");
            health -= bigChange;
            System.out.println("OUCH OUCH OUCH! Health -25: " + health);
            hitsTaken++;
            if(death()) return;
            System.out.println("What now? Enter 1 to ask Father for help or enter 2 to FIGHT BACK");
            int userChoice4 = Integer.parseInt(scanner.nextLine());
            while(userChoice4 <1 || userChoice4 > 2)
            {
                System.out.println("You must select a valid option, your life depends on it");
                System.out.println("What now? Press 1 to ask Father for help or press 2 to FIGHT BACK");
                userChoice4 = Integer.parseInt(scanner.nextLine());
            }
            if(userChoice4 == 1)
            {
                System.out.println("You scream for Father to help you");
                System.out.println("Father stays silent in his seat, petrified");
                System.out.println("Mother lunges towards you and breaks your neck");
                health = 0;
                hitsTaken++;
                death();
            }
            else if(userChoice4 ==2 && morale<50)
            {
                System.out.println("I'm sorry, " + playerName + ", but you do not have enough morale to fight back!");
                System.out.println("Mother doesn't hesitate like you do");
                health = 0;
                hitsTaken++;
                if(death()) return;
            }
            else if(userChoice4 == 2 && morale>=50)
            {
                System.out.println("You karate chop Mother in the neck! She hisses and ");
                System.out.println("With your final piece of strength you peel the fridge door open.");
                System.out.println("JUICE! " + playerName + ", quick! Grab? Yes or No?");
                String userChoice5 = scanner.nextLine();
                while(!userChoice5.equalsIgnoreCase("yes") && !userChoice5.equalsIgnoreCase("no"))
                {
                    System.out.println("Come on " + playerName + "! Are you going to grab the juice or not?");
                    userChoice5 = scanner.nextLine();
                }
                if(userChoice5.equalsIgnoreCase("yes"))
                {
                    health += superChange;
                    System.out.println("It tastes like Heaven. You needed that, " + playerName);
                    System.out.println("Health +50: " + health);
                    juiceCollected = true;
                    juiceChug++;
                }
                else if(userChoice5.equalsIgnoreCase("no"))
                {
                    System.out.println("You were too chicken to simply grab it, " + playerName + "! Now you're too thirsty to fight back. Just run!");
                    morale -= bigChange;
                    System.out.println("Morale " + morale);
                }
            }
        }
    }
    public static void theHallway()
    {
        System.out.println(" The hallway is pitch black, but you still see figures moving in the darkness... ");
        if(juiceCollected)
        {
            System.out.println( playerName + " remember the delicious juice you stole from the fridge? Chug back that sugary liquid courage!");
            System.out.println(playerName + ": Glug, glug, glug");
            juiceChug++;
            health += superChange;
            morale += bigChange;
            System.out.println("Health + 50 " + health);
            System.out.println("Morale +25: " + morale);
            System.out.println("You're totally pumped to kick some demon butt! Lets go!");
        }
        else
        {
            System.out.println("Your throat feels scratchy and your blood sugar is low. If only you had grabbed the delicious juice!");
        }
            System.out.print("Leg it, " + playerName + "! Demon's are lurking, and it isn't just Mother!");
            System.out.print("You sprint down the hallway as shadows claw at you from the walls...");
            Random random = new Random();
            String[] flyingObjects = {"a shattered picture frame", "a football", "A pair of furry slippers", "A hammer"};
            for(int i=0; i< flyingObjects.length;i++)
            {
                System.out.println("Watch out " + playerName + ", flying objects are coming at you at FULL SPEED");
                System.out.println("Press 1 to DUCK or press 2 to DODGE sideways");
                int hitOrMiss = Integer.parseInt(scanner.nextLine());
                while(hitOrMiss<1 || hitOrMiss>2)
                {
                    System.out.println("No time to freeze " + playerName + "! Press 1 to DUCK or press 2 to DODGE:");
                    hitOrMiss = Integer.parseInt(scanner.nextLine());
                }
                int hitChance = random.nextInt(10);
                switch(hitChance)
                {
                    case 1:
                    case 4:
                    case 7:
                        System.out.println("Get a move on couch potato, " + flyingObjects[i] + " nearly gives you a concussion!");
                        health -= tinyChange;
                        System.out.println("Aww man! Health -5: " + health);
                        hitsTaken++;
                        if(death()) return;
                        break;
                
                case 0:
                case 2:
                case 8:
                    System.out.println("Clean dodge, " + playerName + "! That's got you feeling energised. Bring it on invisible demons!");
                    health += bigChange;
                    morale += bigChange;
                    System.out.println("Health +25: " + health);
                    System.out.println("Morale +25: " + morale);
                    break;
                default:
                    System.out.println("Nice reflexes, " + playerName + "! That was a near miss... phewww");
                }
    
            }
        System.out.println("You made it, " + playerName + " But the devilish vibes are still far from over...");
    }
    public static void theMimic()
    {
            if(fatherAlive == false)
            {
                System.out.println("You see someone hurt on the floor. It's Father! It's a miracle!");
                System.out.println("Press 1 to help Father, or press 2 to leave him to his fate");
                int userChoice7 = Integer.parseInt(scanner.nextLine());
                while(userChoice7<1 || userChoice7 > 2)
                {
                    System.out.println(playerName + " I know that it's hard, but you must choose!");
                    System.out.println("Press 1 to help Father, or press 2 to leave him to his fate");
                    userChoice7 = Integer.parseInt(scanner.nextLine());
                }
                if(userChoice7 == 1)
                {
                    System.out.println(playerName + ": Father, come on, lets go, we don't have time");
                    System.out.println("As soon as you touch him, he transforms into the grotesque " + demons[2] + " demon and takes a large chunk out of your arm!");
                    morale = 0;
                    health -= bigChange;
                    hitsTaken++;
                    System.out.println("You don't know what hurts more, your arm or losing Father");
                    System.out.println("Health -25: " + health);
                    System.out.println("Morale: " + morale);
                    if(death()) return;
                }
                else if(userChoice7 == 2)
                {
                    System.out.println("Well done, " + playerName + "You remembered that Mother ate Father whole");
                    System.out.println("That couldn't be him");
                    morale += bigChange;
                }
            }
            
    }            
    public static void sirFluffykins()
    {
            System.out.println(demons[1] + ", a bright pink fluffy demon, trips you over as you run past him");
            System.out.println(demons[1] + ": Aha, got you! You can't escape the Great " + demons[1] + "!");
            health -= tinyChange;
            System.out.println("Ouch! Health -5: " + health);
            hitsTaken++;
            if(death()) return;
            System.out.println(" He's got you " + playerName + " Should you TICKLE him or DISTRACT him? Check your spelling");
            String userChoice8 = scanner.nextLine();
            while(!userChoice8.equalsIgnoreCase("tickle") && !userChoice8.equalsIgnoreCase("distract"))
            {
                System.out.println(demons[1] + " is licking his lips, watching you hungrily... Make a choice, " + playerName);
                System.out.println("Enter TICKLE or DISTRACT to proceed");
                userChoice8 = scanner.nextLine();
            }
            if(userChoice8.equalsIgnoreCase("tickle"))
            {
                System.out.println("You tickle " + demons[1] + "right underneath his bright pink furry pits");
                System.out.println(demons[1] + ": HAHAHAHAHAH No- WAIT - Stop that, I say! HAHAHAHA Don't you know who I am?");
                System.out.println(demons[1] + " was in such hysterical laughter, that he didn't notice you run away!");
                System.out.println("You see the exit door!");
            }
            else if(userChoice8.equalsIgnoreCase("distract"))
            {
                System.out.println(playerName + ": Look over there, the person playing this game is about to close the console!");
                System.out.println("Wait, not yet! You didn't even let me finish my evil monologue first!");
                System.out.println("You take the chance while " + demons[1] + " is distracted and leg it");
                System.out.println("The exit door is right ahead");
            }
    }
    public static void decayFace()
    {
        System.out.println("But a beautiful woman approaches you first. She is wearing a wooly scarf that covers her mouth");
        System.out.println("Beautiful Woman: Please excuse my scarf, I am just so cold");
        System.out.println( playerName + ": We should't be here, we have to go!");
        System.out.println("Beautiful Woman: Wait," + playerName + ", before we leave please tell me, do I look pretty?");
        System.out.println("Wait a minute... How did she know your name, " + playerName);
        System.out.println("Press 1 to tell the woman that she is pretty, or press 2 to keep running");
        int userChoice9 = Integer.parseInt(scanner.nextLine());
        while(userChoice9<1 || userChoice9>2)
        {
            System.out.println("Don't be rude, she is waiting");
            System.out.println("Press 1 to tell the woman that she is pretty, or press 2 to ignore her");
            userChoice9 = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice9 == 1)
        {
            System.out.println("The Beautiful Woman rips off her scarf to reveal a slashed, gory smile... ");
            System.out.println("This is no ordinary woman... that's " + demons[0] + "!");
            System.out.println(demons[0] + " rips your heart out of your body and eats it in front of you!");
            health = 0;
            hitsTaken++;
            if(death()) return;
        }
        else if(userChoice9 == 2)
        {
            System.out.println( playerName + ": Not today Satan!");
            System.out.println("That beautiful woman is actually " + demons[0]);
            System.out.println("You shove the demon aside with all of your strength and leap through the front door");
        }
    }
    public static void winnerWinner()
    {
        System.out.println("You fall onto the grass in your garden, with a big THUD");
        System.out.println(demons[1] + ", " + demons[2] + ", " + demons[0] + " and Mother all smile and wave before the front door slams shut and your house burns down to a crisp");
        System.out.println("Though you are sad that Father didn't make it, at least you're still living and breathing, " + playerName + ".");
        System.out.println("You'll need a lot of therapy though...");
        System.out.println("========================================================================");
        System.out.println("                              WINNING STATS                             ");
        System.out.println("========================================================================");
        System.out.println("                         Health: " + health);
        System.out.println("                         Morale: " + morale);
        System.out.println("                        Hits taken: " + hitsTaken);
        System.out.println("                      No. of juices chugged: " + juiceChug);
        System.out.println("                       Juice collected?: " + juiceCollected);
        System.out.println("========================================================================");
    }
    // This method is to insert a typewriter effect for the program resembling arcade-style horror text
    public static void typeText(String message)
    {
        for(int i=0; i< message.length(); i++)
        {
            System.out.print(message.charAt(i));
            Thread.sleep(35); // Speed in milliseconds 
        }
        System.out.println(); // instructs java to move to the next line once it is finished.
    }
    public static boolean death()
    {
        if(health <=0)
        {
            System.out.println(playerName + ", stay with me...");
            System.out.println(playerName + "...?");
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
