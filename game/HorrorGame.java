package game;

import java.util.Scanner;
import java.util.Random;

import characters.Player;
import rooms.Room;
import juiceState.Juice;

public class HorrorGame
{
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    public static Player player = new Player();
    public static Juice juice = new Juice();
    public static final int tinyChange =5, smallChange = 10, bigChange = 25, superChange = 50;
    static String[] demons = {"Decay Face", "Sir Fluffykins", "The Mimic"};
    static boolean fatherSaved = false;
    public static void main(String[] args)
    {
        introduction();

        Room[] rooms = 
        {
            new Room("Enter Kitchen", "Mother", "stove and kitchen knives"),
            new Room("juice", "Mother", "Fridge"),
            new Room("The Hallway", "Shadow Demons", "Flying household objects"),
            new Room("The Mimic", "Mimic", " an injured figure on the floor"),
            new Room("Sir Fluffykins", "Sir Fluffykins", "bright pink fluffy demon"),
            new Room("Decay Face", "Decay Face", "wearing a wooly scarf")
        };
        // Loops through each room one by one from 0 up to 5.
        for (int i = 0; i< rooms.length; i++)
        {   
            //Stops the room progression immediately if the player died in the room before.
            if(!player.alive)
            {
                break;
            }
            // Picks the current room we are in.
            Room currentRoom = rooms[i];
            /* This checks which room number (i) we are on, calls that room method
            and passes currentRoom into the method so we can edit the method inside
            to read/change this room's data
            */
           if (i == 0)
           {
            breakfast(currentRoom);
           }
           else if(i == 1)
           {
            juiceAsk(currentRoom);
           }
           else if(i == 2)
           {
            theHallway(currentRoom);
           }
           else if(i == 3)
           {
            theMimic(currentRoom);
           }
           else if(i == 4)
           {
            sirFluffykins(currentRoom);
           }
           else if(i == 5)
           {
            decayFace(currentRoom);
           }
        }
        if(player.alive)
        {
            winnerWinner();
        }
        scanner.close();
    } 
    public static void introduction()
    {

        typeText("Who dares ENTER here?");
        typeText("What do they call you?");
        player.playerName = scanner.nextLine();

        typeText("You shouldn't be here, " + player.playerName);
        
        typeText("What is Mother's name?");
        player.mothersName = scanner.nextLine();

        typeText("I don't mean to pry, " + player.playerName + ", but what is Father's name?");
        player.fathersName = scanner.nextLine();
        
        typeText(player.mothersName + " isn't feeling like herself...");
        typeText("Don't say I didn't warn you...");

    }
    public static void breakfast(Room currentRoom)
    {
        typeText("Breakfast smells delicious as ever");
        typeText("You rush downstairs to join your parents in the kitchen");

        typeText("Father is sat at the table, " + currentRoom.getDemon() + " faces away from the both of you by the " + currentRoom.getFeature());
        pause(1500);
        System.out.println("PRESS 1 to greet " + currentRoom.getDemon() + " or PRESS 2 to greet Father");
        int userChoice = Integer.parseInt(scanner.nextLine());
        while(userChoice<1 || userChoice>2)
        {
            typeText("Nice try, " + player.playerName + ", but you must follow the rules, " + currentRoom.getDemon() + " is waiting!");
            pause(1500);
            System.out.println("PRESS 1 to greet Mother or 2 to greet Father");
            userChoice = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice==1)
        {
            typeText(currentRoom.getDemon() + " throws a kitchen knife at you, giving you a nasty gash on your arm");
            typeText(currentRoom.getDemon() +": Sorry, " + player.playerName + ", the knife slipped from my hands... HAHAHAHHAHAHA");
            player.takeDamage(bigChange);
            player.loseMorale(smallChange);

        }
        else if(userChoice==2)
        {
            typeText("Father gives you a small, worried smile");
            typeText("You've always loved Father's smile, " + player.playerName);
            player.getMorale(smallChange);
        }
    }
    public static void juiceAsk(Room currentRoom)
    {
        typeText("As you take a seat next to Father, you realise that you are thirsty, " +  currentRoom.getName() + " sounds good");
        pause(1500);
        System.out.println("PRESS 1 to ask Father for " + currentRoom.getName() + " or PRESS 2 to ask " + currentRoom.getDemon());
        int userChoice1 = Integer.parseInt(scanner.nextLine());
        while(userChoice1<1 || userChoice1>2)
        {
            typeText("Don't be shy, " + player.playerName + ", choose a parent to fetch you some " +  currentRoom.getName());
            pause(1500);
            System.out.println("PRESS 1 to ask Father for " + currentRoom.getName() +  " or PRESS 2 to ask " + currentRoom.getDemon());
            userChoice1 = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice1 == 1)
        {
            typeText("Father nods, then rises from his seat");
            typeText(currentRoom.getDemon() + " slams her spatula hard on the counter");
            typeText("Father jumps, then quickly sits back down");
            player.loseMorale(bigChange);
            typeText("You feel terrible for Father");
            pause(1000);
            System.out.println("What will you do, " +player.playerName + "? ENTER 1 to defend Father or ENTER 2 to tell Father to defend himself");
            int userChoice2 = Integer.parseInt(scanner.nextLine());
            while(userChoice2 < 1 || userChoice2 > 2)
            {
                typeText("Ah ah ah, that was not a valid option");
                pause(1500);
                System.out.println("What will you do, " + player.playerName + "? ENTER 1 to defend Father or ENTER 2 to tell Father to defend himself");
                userChoice2 = Integer.parseInt(scanner.nextLine());
            }
            if(userChoice2 == 1)
            {
                typeText("You tell " + currentRoom.getDemon() + " that she is acting like a real meanie");
                typeText(currentRoom.getDemon() +"'s head twists 180 degrees to stare at you directly");
                typeText(currentRoom.getDemon() + ": " + player.playerName + ", that is no way to speak to " + currentRoom.getDemon() + ", apologise at once");
                pause(1500);
                System.out.println("ENTER 1 to refuse or ENTER 2 to apologise");
                int userChoice3 = Integer.parseInt(scanner.nextLine());
                while(userChoice3 < 1 || userChoice3 > 2 )
                {
                    typeText(currentRoom.getDemon() + " is waiting for a valid reply");
                    pause(1500);
                    System.out.println("PRESS 1 to stand on business or PRESS 2 to apologise");
                    userChoice3 = Integer.parseInt(scanner.nextLine());
                }
                if(userChoice3 == 1)
                {
                    typeText("You tell " + currentRoom.getDemon() + " that she is acting crazy");
                    typeText(currentRoom.getDemon() + " smiles, revealing razor sharp teeth");
                    typeText("She lunges at you...");
                    player.instantDeath();
                    if(death()) return;
                }
                else if(userChoice3 == 2)
                {
                    typeText("You apologise quickly");
                    typeText(currentRoom.getDemon() + ": Get out of my sight, " + player.playerName + ", you do not want me to catch you");
                    pause(1500);
                    System.out.println("RUN");
                }
            }
            else if(userChoice2==2)
                {
                    typeText("You tell Father to stop being such a wuss, he nods shakily");
                    typeText("Father: " + player.mothersName + ", I don't know what has gotten into you but this is unacceptable-");
                    typeText("Before Father can finish his sentence... " + currentRoom.getDemon() + " lunges and swallows him whole");
                    pause(1500);
                    typeText(player.playerName + ": DAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD...");
                    pause(1500);
                    typeText("And its all your fault, " + player.playerName + "...");
                    player.moraleFatality();
                    System.out.println("RUN!");
                    player.fatherAlive = false;
                }
            }
        else if(userChoice1 == 2)
        {
            typeText("You quietly ask " + currentRoom.getDemon() + " for " + currentRoom.getName());
            typeText(currentRoom.getDemon() + ": Come and fetch it yourself, " + player.playerName);
            typeText("You nervously walk toward the " + currentRoom.getFeature() + " and open the door");
            typeText("Out of nowhere, " + currentRoom.getDemon() + " slams the door shut on your arm. You writhe in pain");
            player.takeDamage(bigChange);
            if(death()) return;
            pause(1500);
            System.out.println("OUCH OUCH OUCH!");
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
                typeText(currentRoom.getDemon() + " lunges towards you and breaks your neck");
                player.instantDeath();
                if(death()) return;
            }
            else if(userChoice4 ==2 && player.morale<50)
            {
                typeText("I'm sorry, " + player.playerName + ", but you do not have enough morale to fight back!");
                pause(1500);
                typeText(currentRoom.getDemon() + " doesn't hesitate like you...");
                player.instantDeath();
                if(death()) return;
            }
            else if(userChoice4 == 2 && player.morale>=50)
            {
                typeText("You karate chop " + currentRoom.getDemon() + " in the neck! She hisses...");
                typeText("With your final piece of strength you peel the fridge door open.");
                pause(1500);
                System.out.println(currentRoom.getName() + "! " + player.playerName + ", quick! Will you grab it? YES or NO?");
                String userChoice5 = scanner.nextLine();
                while(!userChoice5.equalsIgnoreCase("YES") && !userChoice5.equalsIgnoreCase("no"))
                {
                    typeText("Come on " + player.playerName + "! Are you going to grab the " +  currentRoom.getName() + " or not?");
                    pause(1000);
                    System.out.println("ENTER YES or NO");
                    userChoice5 = scanner.nextLine();
                }
                if(userChoice5.equalsIgnoreCase("YES"))
                {
                    juice.drink();
                    typeText("It tastes like Heaven. You needed that, " + player.playerName);

                }
                else if(userChoice5.equalsIgnoreCase("NO"))
                {
                    typeText("You were too chicken to simply grab the bottle, " + player.playerName + "! Now you're too thirsty to fight back. Just run!");
                    player.loseMorale(bigChange);
                }
            }
        }
    }
    public static void theHallway(Room currentRoom)
    {
        typeText(currentRoom.getName() + " is pitch black, but you still see " + currentRoom.getDemon() + " moving in the darkness... ");
        typeText("Leg it, " + player.playerName + "! " + currentRoom.getDemon() + "'s are lurking, and it isn't just Mother!");
        typeText("You sprint down the hallway as  " + currentRoom.getFeature() + " are mysteriously hurled at you, at lightening speed");
        
        String[] flyingObjects = {"a shattered family portrait", "a football", "a furry slipper", "a hammer", "a toothbrush", "an ironing board", "a mobile phone", "a water bottle", "a toilet seat", " a mirror"};
            for(int i=0; i< flyingObjects.length;i++)
            {
                typeText("Watch out " + player.playerName + ", " + flyingObjects[i] + " is coming at you at FULL SPEED");
                System.out.println("PRESS 1 to DUCK or PRESS 2 to DODGE sideways");
                int hitOrMiss = Integer.parseInt(scanner.nextLine());
                while(hitOrMiss<1 || hitOrMiss>2)
                {
                    System.out.println("No time to freeze " + player.playerName + "! PRESS 1 to DUCK or PRESS 2 to DODGE");
                    hitOrMiss = Integer.parseInt(scanner.nextLine());
                }
                int hitChance = random.nextInt(10);
                switch(hitChance)
                {
                    case 1:
                    case 4:
                    case 7:
                        typeText("Get a move on couch potato, " + flyingObjects[i] + " nearly gives you a concussion!");
                        player.takeDamage(smallChange);
                        if(death()) return;
                        System.out.println("Aww man, that stings");
                        break;
                
                case 0:
                case 2:
                case 8:
                    typeText("Clean dodge, " + player.playerName + "! That's got you feeling energised. Bring it on invisible demons!");
                    player.getHealth(smallChange);
                    player.getMorale(smallChange);
                    break;
                default:
                    typeText("Nice reflexes, " + player.playerName + "! That was close... phewww");
                }
    
            }
        pause(2000);
        System.out.println("You only just made it, " + player.playerName + " But the devilish vibes are still far from over...");
    }
    public static void theMimic(Room currentRoom)
    {
            if(player.fatherAlive == false)
            {
                typeText("You spot " + currentRoom.getFeature() + ". It looks like Father!");
                pause(1500);
                System.out.println("PRESS 1 to help Father, or PRESS 2 to leave him to his fate");
                int userChoice7 = Integer.parseInt(scanner.nextLine());
                while(userChoice7<1 || userChoice7 > 2)
                {
                    typeText(player.playerName + " I know that it's hard, but you must choose!");
                    pause(1000);
                    System.out.println("PRESS 1 to help Father, or PRESS 2 to leave him to his fate");
                    userChoice7 = Integer.parseInt(scanner.nextLine());
                }
                if(userChoice7 == 1)
                {
                    typeText(player.playerName + ": Father, come on, lets go, we don't have time");
                    typeText("As soon as you touch " + player.fathersName + ", he transforms into the grotesque " + currentRoom.getDemon() + " demon and takes a large chunk out of your arm!");
                    player.moraleFatality();
                    player.takeDamage(bigChange);
                    if(death()) return;
                    typeText("You don't know what hurts more, your arm or losing Father, but you must keep going.");
                    typeText("You hear a creepy cat-like purr further ahead");
                    pause(1500);
                }
                else if(userChoice7 == 2)
                {
                    pause(1500);
                    typeText("Well done, " + player.playerName + "You remembered that Mother already ate Father whole");
                    player.getMorale(bigChange);
                    typeText("You hear a low-pitched purr further ahead");
                }
            }
            
    }            
    public static void sirFluffykins(Room currentRoom)
    {
            typeText(currentRoom.getDemon() + ", a " + currentRoom.getFeature() + ", trips you over as you run past him");
            typeText(currentRoom.getDemon() + ": Aha, got you! You can't escape the Great " + currentRoom.getDemon() + "!");
            player.takeDamage(tinyChange);
            if(death()) return;
            System.out.println(player.playerName + ": Um, do you mind? That hurt...");
            pause(1500);
            typeText(currentRoom.getDemon() + " has climbed on top of you, " + player.playerName + ", will you TICKLE or DISTRACT him to escape?");
            String userChoice8 = scanner.nextLine();
            while(!userChoice8.equalsIgnoreCase("tickle") && !userChoice8.equalsIgnoreCase("distract"))
            {
                typeText(currentRoom.getDemon() + " is licking his lips, watching you hungrily... Check your spelling and make a choice, " + player.playerName);
                pause(1500);
                System.out.println("ENTER TICKLE or DISTRACT to proceed");
                userChoice8 = scanner.nextLine();
            }
            if(userChoice8.equalsIgnoreCase("tickle"))
            {
                typeText("You tickle " + currentRoom.getDemon() + "right underneath his " + currentRoom.getFeature() + " pits");
                typeText(currentRoom.getDemon() + ": HAHAHAHAHAH No- WAIT - Stop that, I say! HAHAHAHA Don't you know who I am?");
                typeText(currentRoom.getDemon() + " was in such hysterical laughter, that he didn't notice you run away!");
                pause(1500);
                System.out.println("You see the EXIT door!");
            }
            else if(userChoice8.equalsIgnoreCase("distract"))
            {
                typeText(player.playerName + ": Look over there, the REAL person playing this game is about to close the console!");
                typeText(currentRoom.getDemon() + ": Wait, not yet! You didn't even let me finish my evil monologue first!");
                typeText("You take the chance while " + currentRoom.getDemon() + " is distracted and leg it");
                pause(1500);
                System.out.println("The EXIT door is right ahead");
            }
    }
    public static void decayFace(Room currentRoom)
    {
        if(juice.collected)
            {
                typeText(player.playerName + " remember the delicious juice you stole from the fridge? CHUG IT");
                juice.drink();
                pause(1500);
                typeText("You're totally pumped to kick some demon butt! Lets go!");
            }
            else
            {
                typeText("Your throat feels scratchy and your blood sugar is low. If only you had grabbed that delicious " + currentRoom.getName() + " in time!");
                player.takeDamage(smallChange);
                pause(1500);
                if(death()) return;
            }
        typeText("You stop cold in your tracks, a beautiful woman approaches you... She is " + currentRoom.getFeature() + " that covers her mouth");
        typeText("Beautiful Woman: Please excuse my scarf, I am just so cold");
        pause(1500);
        typeText(player.playerName + ": We should't be here, we have to go!");
        pause(1500);
        typeText("Beautiful Woman: Wait, " + player.playerName + ", before we leave, please tell me, do I look pretty?");
        pause(1000);
        typeText("Wait a minute... How did she know your name?");
        pause(3000);
        System.out.println("PRESS 1 to tell the woman that she is pretty, or PRESS 2 to keep running");
        int userChoice9 = Integer.parseInt(scanner.nextLine());
        while(userChoice9<1 || userChoice9>2)
        {
            typeText("Don't keep the Lady waiting, " + player.playerName);
            pause(1500);
            System.out.println("PRESS 1 to tell the woman that she is pretty, or PRESS 2 to ignore her");
            userChoice9 = Integer.parseInt(scanner.nextLine());
        }
        if(userChoice9 == 1)
        {
            typeText("The Beautiful Woman rips off her scarf to reveal a slashed, gory smile... ");
            typeText("This is no ordinary woman... that's- thats- " + currentRoom.getDemon() + "!");
            pause(1500);
            typeText(currentRoom.getDemon() + " rips your heart out of your body and eats it right in front of you!");
            player.instantDeath();
            pause(1500);
            if(death()) return;
        }
        else if(userChoice9 == 2)
        {
            typeText( player.playerName + ": Something's fishy, and it isn't just your breath!");
            typeText("Your suspicions are right! That beautiful woman is actually " + currentRoom.getDemon() + "!!!");
            typeText("You shove the demon aside with all of your strength and leap through the front door");
            pause(1500);
        }
    }
    public static void winnerWinner()
    {
        if(player.morale>60 && player.fatherAlive == true)
        {
            typeText("You look back inside the doorway to see " + demons[0] + ", " + demons[1] + ", " + demons[2] + " and Mother smiling and waving at you");
            typeText("Your spirit is so high that you won't let pesky demons keep you both apart");
            typeText(player.playerName + ": " + player.fathersName + "? Dad?! PLEASE COME OUT, I NEED YOU" );
            pause(3000);
            typeText(player.fathersName + " leaps through the doorway, past the ruthless demons and crashes onto the grass right next to you");
            player.getMorale(superChange);
            typeText("You pull each other into a tearful embrace. You survived... together");
            typeText("Congratulations, " + player.playerName + "! You survived the nightmare and saved half of your family, (sucks for Mom, though)");
            fatherSaved = true;

        }
        else
        {
        typeText("You fall onto the grass in your garden, with a big THUD");
        typeText(demons[1] + ", " + demons[2] + ", " + demons[0] + " and Mother all smile and wave before the front door slams shut and your house burns down to a crisp");
        typeText("Though you are sad that Father didn't make it, at least you're still living and breathing, " + player.playerName + ".");
        typeText("You'll probably need a lot of therapy though...");
        pause(1000);
        typeText("Congratulations... I think?");
        }

        typeText("WINNER WINNER WINNER");
        System.out.println("====================================================");
        System.out.println("                   WINNING STATS                 ");
        System.out.println("====================================================");
        System.out.println("                    Health: " +player.health);
        System.out.println("                    Morale: " + player.morale);
        System.out.println("                  Hits taken: " + player.hitsTaken);
        System.out.println("              No. of juices chugged: " + juice.chugged);
        System.out.println("                   Health boosts: " + player.healthBoosts);
        System.out.println("                 Juice collected?: " + juice.collected);
        System.out.println("                   Morale hits: " + player.moralePenalty);
        System.out.println("                   Morale boosts: " + player.moraleBoosts);
        System.out.println("                   Father saved?: " + fatherSaved);
        System.out.println("====================================================");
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
        if(player.health <=0)
        {
            typeText(player.playerName + ", stay with me...");
            typeText(player.playerName + "...?");
            pause(1500);
            typeText("GAME OVER");
            System.out.println("====================================================");
            System.out.println("                   AUTOPSY REPORT                   ");
            System.out.println("====================================================");
            System.out.println("                    Health: " +player.health);
            System.out.println("                    Morale: " + player.morale);
            System.out.println("                  Hits taken: " + player.hitsTaken);
            System.out.println("              No. of juices chugged: " + juice.chugged);
            System.out.println("                   Health boosts: " + player.healthBoosts);
            System.out.println("                 Juice collected?: " + juice.collected);
            System.out.println("                   Morale hits: " + player.moralePenalty);
            System.out.println("                   Morale boosts: " + player.moraleBoosts);
            System.out.println("                   Father saved?: " + fatherSaved);
            System.out.println("====================================================");
            player.alive = false;
            return true;
        }
        return false;
    }

}
