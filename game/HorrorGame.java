package game;

import java.util.Scanner;
import java.util.Random;

import characters.Player;
import rooms.Room;
import statechange.StateChanges;
import juiceState.Juice;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/*
Main controller for the console horror game loop, room encounters, choice validation,
stat/outcome summaries and end of run song file generation.
*/
public class HorrorGame
{
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    public static Player player = new Player();
    static StateChanges stateChanges = new StateChanges();
    public static Juice juice = new Juice();
    static String[] demons = {"Decay Face", "Sir Fluffykins", "The Mimic"};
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
            if(!player.getAlive())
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
        if(player.getAlive())
        {
            winnerWinner();
        }
        scanner.close();
    } 
    // Collects player and parent names to personalise dialogue
    public static void introduction()
    {

        typeText("Who dares ENTER here?");
        typeText("What do they call you?");
        player.setPlayerName(scanner.nextLine());

        typeText("You shouldn't be here, " + player.getPlayerName());
        
        typeText("What is Mother's name?");
        player.setMothersName(scanner.nextLine());

        typeText("I don't mean to pry, " + player.getPlayerName() + ", but what is Father's name?");
        player.setFathersName(scanner.nextLine());
        
        typeText(player.getMothersName() + " isn't feeling like herself...");
        typeText("Don't say I didn't warn you...");

    }
    // Handles the opening kitchen scene and initial greeting choice.
    public static void breakfast(Room currentRoom)
    {
        typeText("Breakfast smells delicious as ever");
        typeText("You rush downstairs to join your parents in the kitchen");

        typeText("Father is sat at the table, " + currentRoom.getDemon() + " faces away from the both of you by the " + currentRoom.getFeature());
        pause(1500);
        System.out.println("PRESS 1 to greet " + currentRoom.getDemon() + " or PRESS 2 to greet Father");
        int userChoice = getChoice(1, 2, "Nice try, " + player.getPlayerName() + ", but you must follow the rules, " + currentRoom.getDemon() + " is waiting!", "PRESS 1 to greet Mother or 2 to greet Father");

        if(userChoice==1)
        {
            typeText(currentRoom.getDemon() + " throws a kitchen knife at you, giving you a nasty gash on your arm");
            typeText(currentRoom.getDemon() +": Sorry, " + player.getPlayerName() + ", the knife slipped from my hands... HAHAHAHHAHAHA");
            player.takeDamage(stateChanges.getSmallChange());
            player.loseMorale(stateChanges.getSmallChange());

        }
        else if(userChoice==2)
        {
            typeText("Father gives you a small, worried smile");
            typeText("You've always loved Father's smile, " + player.getPlayerName());
            player.addMorale(stateChanges.getSmallChange());
        }
    }
    // Handles the fridge/juice encounter and branching choices involving Mother and Father.
    public static void juiceAsk(Room currentRoom)
    {
        typeText("As you take a seat next to Father, you realise that you are thirsty, " +  currentRoom.getName() + " sounds good");
        pause(1500);
        System.out.println("PRESS 1 to ask Father for " + currentRoom.getName() + " or PRESS 2 to ask " + currentRoom.getDemon());
        int userChoice1 = getChoice(1, 2, "Don't be shy, " + player.getPlayerName() + ", choose a parent to fetch you some " +  currentRoom.getName(), "PRESS 1 to ask Father for " + currentRoom.getName() +  " or PRESS 2 to ask " + currentRoom.getDemon());
        if(userChoice1 == 1)
        {
            typeText("Father nods, then rises from his seat");
            typeText(currentRoom.getDemon() + " slams her spatula hard on the counter");
            typeText("Father jumps, then quickly sits back down");
            player.loseMorale(stateChanges.getBigChange());
            typeText("You feel terrible for Father");
            pause(1000);

            System.out.println("What will you do, " +player.getPlayerName() + "? ENTER 1 to defend Father or ENTER 2 to tell Father to defend himself");
            int userChoice2 = getChoice(1, 2, "Ah ah ah, that was not a valid option", "What will you do, " + player.getPlayerName() + "? ENTER 1 to defend Father or ENTER 2 to tell Father to defend himself");
            if(userChoice2 == 1)
            {
                typeText("You tell " + currentRoom.getDemon() + " that she is acting like a real meanie");
                typeText(currentRoom.getDemon() +"'s head twists 180 degrees to stare at you directly");
                typeText(currentRoom.getDemon() + ": " + player.getPlayerName() + ", that is no way to speak to " + currentRoom.getDemon() + ", apologise at once");
                pause(1500);
                System.out.println("ENTER 1 to refuse or ENTER 2 to apologise");
                int userChoice3 = getChoice(1, 2, currentRoom.getDemon() + " is waiting for a valid reply", "PRESS 1 to stand on business or PRESS 2 to apologise");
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
                    typeText(currentRoom.getDemon() + ": Get out of my sight, " + player.getPlayerName() + ", you do not want me to catch you");
                    pause(1500);
                    System.out.println("RUN");
                }
            }
            else if(userChoice2==2)
                {
                    typeText("You tell Father to stop being such a wuss, he nods shakily");
                    typeText("Father: " + player.getMothersName() + ", I don't know what has gotten into you but this is unacceptable-");
                    typeText("Before Father can finish his sentence... " + currentRoom.getDemon() + " lunges and swallows him whole");
                    pause(1500);
                    typeText(player.getPlayerName() + ": DAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD...");
                    pause(1500);
                    typeText("And its all your fault, " + player.getPlayerName() + "...");
                    player.moraleFatality();
                    System.out.println("RUN!");
                    player.setFatherAlive(false);
                }
            }
        else if(userChoice1 == 2)
        {
            typeText("You quietly ask " + currentRoom.getDemon() + " for " + currentRoom.getName());
            typeText(currentRoom.getDemon() + ": Come and fetch it yourself, " + player.getPlayerName());
            typeText("You nervously walk toward the " + currentRoom.getFeature() + " and open the door");
            typeText("Out of nowhere, " + currentRoom.getDemon() + " slams the door shut on your arm. You writhe in pain");
            player.takeDamage(stateChanges.getBigChange());
            if(death()) return;
            pause(1500);
            System.out.println("OUCH OUCH OUCH!");
            pause(1500);
            System.out.println("What now? ENTER 1 to ask Father for help or ENTER 2 to FIGHT BACK");
            int userChoice4 = getChoice(1, 2, "You must select a valid option, your life depends on it", "What now? PRESS 1 to ask Father for help or PRESS 2 to FIGHT BACK");
            if(userChoice4 == 1)
            {
                typeText("You scream for Father to help you");
                typeText("Father stays silent in his seat, petrified");
                pause(1500);
                typeText(currentRoom.getDemon() + " lunges towards you and breaks your neck");
                player.instantDeath();
                if(death()) return;
            }
            else if(userChoice4 ==2 && player.getMorale()<50)
            {
                typeText("I'm sorry, " + player.getPlayerName() + ", but you do not have enough willpower to fight back, you freeze...");
                pause(1500);
                typeText(currentRoom.getDemon() + " doesn't hesitate like you...");
                player.instantDeath();
                if(death()) return;
            }
            else if(userChoice4 == 2 && player.getMorale()>=50)
            {
                typeText("You karate chop " + currentRoom.getDemon() + " in the neck! She hisses...");
                typeText("With your final piece of strength you peel the fridge door open.");
                pause(1500);
                System.out.println(currentRoom.getName() + "! " + player.getPlayerName() + ", quick! Will you grab it? YES or NO?");
                String userChoice5 = scanner.nextLine();
                while(!userChoice5.equalsIgnoreCase("YES") && !userChoice5.equalsIgnoreCase("no"))
                {
                    typeText("Come on " + player.getPlayerName() + "! Are you going to grab the " +  currentRoom.getName() + " or not?");
                    pause(1000);
                    System.out.println("ENTER YES or NO");
                    userChoice5 = scanner.nextLine();
                }
                if(userChoice5.equalsIgnoreCase("YES"))
                {
                    juice.drink();
                    typeText("It tastes like Heaven. You needed that, " + player.getPlayerName());

                }
                else if(userChoice5.equalsIgnoreCase("NO"))
                {
                    typeText("You were too chicken to simply grab the bottle, " + player.getPlayerName() + "! Now you're too thirsty to fight back. Just run!");
                    player.loseMorale(stateChanges.getBigChange());
                }
            }
        }
    }
    // Runs the hallway dodge sequence against flying household objects and random hit rolls
    public static void theHallway(Room currentRoom)
    {
        typeText(currentRoom.getName() + " is pitch black, but you still see " + currentRoom.getDemon() + " moving in the darkness... ");
        typeText("Leg it, " + player.getPlayerName() + "! " + currentRoom.getDemon() + "'s are lurking, and it isn't just Mother!");
        typeText("You sprint down the hallway as  " + currentRoom.getFeature() + " are mysteriously hurled at you, at lightening speed");
        
        String[] flyingObjects = {"a shattered family portrait", "a football", "a furry slipper", "a hammer", "a toothbrush", "an ironing board", "a mobile phone", "a water bottle", "a toilet seat", "a mirror"};
            for(int i=0; i< flyingObjects.length;i++)
            {
                typeText("Watch out " + player.getPlayerName() + ", " + flyingObjects[i] + " is coming at you at FULL SPEED");
                System.out.println("PRESS 1 to DUCK or PRESS 2 to DODGE sideways");
                int hitOrMiss = getChoice(1, 2, "No time to freeze, " + player.getPlayerName() + "!", "PRESS 1 to DUCK or PRESS 2 to DODGE");
                int hitChance = random.nextInt(10);
                if(hitOrMiss == 2 && player.getMorale() >= 70)
                {
                    // Dodging sideways shifts the roll slightly to give a better shot at a clean dodge if player presses 2 and has a morale equal to or greater than 70
                    hitChance = (hitChance + 1) % 10;
                }
                else if(hitOrMiss == 2 && player.getMorale() < 70)
                {
                    // Dodging sideways shifts the roll to give a slightly worse shot at a clean dodge if player presses 2 and has a morale equal to or less than 70
                    hitChance = (hitChance -1 +10) % 10;
                }
                switch(hitChance)
                {
                    case 0:
                    case 1:
                    case 2:
                        typeText("Get a move on couch potato, " + flyingObjects[i] + " nearly gives you a concussion!");
                        player.takeDamage(stateChanges.getSmallChange());
                        if(death()) return;
                        System.out.println("Aww man, that stings");
                        break;
                
                case 7:
                case 8:
                case 9:
                    typeText("Clean dodge, " + player.getPlayerName() + "! That's got you feeling energised. Bring it on invisible demons!");
                    player.addHealth(stateChanges.getSmallChange());
                    player.addMorale(stateChanges.getSmallChange());
                    break;
                default:
                    typeText("woah, " + player.getPlayerName() + "! That was close... gulp");
                    player.loseMorale(stateChanges.getTinyChange());
                }
    
            }
        pause(2000);
        System.out.println("You only just made it, " + player.getPlayerName() + " But the devilish vibes are still far from over...");
    }
    // Handles the Mimic trp when Father was aleady dead earlier in the story.
    public static void theMimic(Room currentRoom)
    {
            if(player.getFatherAlive() == false)
            {
                typeText("You spot " + currentRoom.getFeature() + ". It looks like Father!");
                pause(1500);
                System.out.println("PRESS 1 to help Father, or PRESS 2 to leave him to his fate");
                int userChoice7 = getChoice(1, 2, player.getPlayerName() + " I know that it's hard, but you must choose!", "PRESS 1 to help Father, or PRESS 2 to leave him to his fate");
                if(userChoice7 == 1)
                {
                    typeText(player.getPlayerName() + ": Father, come on, lets go, we don't have time");
                    typeText("As soon as you touch " + player.getFathersName() + ", he transforms into the grotesque " + currentRoom.getDemon() + " demon and takes a large chunk out of your arm!");
                    player.moraleFatality();
                    player.takeDamage(stateChanges.getBigChange());
                    if(death()) return;
                    typeText("You don't know what hurts more, your arm or losing Father, but you must keep going.");
                    typeText("You hear a creepy cat-like purr further ahead");
                    pause(1500);
                }
                else if(userChoice7 == 2)
                {
                    pause(1500);
                    typeText("Well done, " + player.getPlayerName() + "You remembered that Mother already ate Father whole");
                    player.addMorale(stateChanges.getBigChange());
                    typeText("You hear a low-pitched purr further ahead");
                }
            }
            else
            {
                typeText("You run past a strange shadowy figure crouched tightly along the wall... smart move.");
                typeText("You continue running until you spot a giant, furry bright pink tail wrap around the corner...");
                pause(1000);
                typeText(player.getPlayerName() + ": What the hell is that?!");
                typeText("Oh, him? That's " + demons[1]);
    
            }      
    }
    // Handles the sirFluffykins encounter with text-based escape choices
    public static void sirFluffykins(Room currentRoom)
    {
            typeText(currentRoom.getDemon() + ", a " + currentRoom.getFeature() + ", trips you over as you run past him");
            typeText(currentRoom.getDemon() + ": Aha, got you! You can't escape the Great " + currentRoom.getDemon() + "!");
            player.takeDamage(stateChanges.getTinyChange());
            if(death()) return;
            System.out.println(player.getPlayerName() + ": Um, do you mind? That hurt...");
            pause(1500);
            typeText(currentRoom.getDemon() + " has climbed on top of you, " + player.getPlayerName() + ", will you TICKLE or DISTRACT him to escape?");
            String userChoice8 = scanner.nextLine();
            while(!userChoice8.equalsIgnoreCase("tickle") && !userChoice8.equalsIgnoreCase("distract"))
            {
                typeText(currentRoom.getDemon() + " is licking his lips, watching you hungrily... Check your spelling and make a choice, " + player.getPlayerName());
                pause(1500);
                System.out.println("ENTER TICKLE or DISTRACT to proceed");
                userChoice8 = scanner.nextLine();
            }
            if(userChoice8.equalsIgnoreCase("tickle"))
            {
                typeText("You tickle " + currentRoom.getDemon() + " right underneath his " + currentRoom.getFeature() + " pits");
                typeText(currentRoom.getDemon() + ": HAHAHAHAHAH No- WAIT - Stop that, I say! HAHAHAHA Don't you know who I am?");
                typeText(currentRoom.getDemon() + " was in such hysterical laughter, that he didn't notice you run away!");
                pause(1500);
                System.out.println("You see the EXIT door!");
            }
            else if(userChoice8.equalsIgnoreCase("distract"))
            {
                typeText(player.getPlayerName() + ": Look over there, the REAL person playing this game is about to close the console!");
                typeText(currentRoom.getDemon() + ": Wait, not yet! You didn't even let me finish my evil monologue first!");
                typeText("You take the chance while " + currentRoom.getDemon() + " is distracted and leg it");
                pause(1500);
                System.out.println("The EXIT door is right ahead");
            }
    }
    // Handles Decay Face enounter, juice consumption and front door escape choice 
    public static void decayFace(Room currentRoom)
    {
        if(juice.getCollected())
            {
                typeText(player.getPlayerName() + " remember the delicious juice you stole from the fridge? CHUG IT");
                juice.drink();
                pause(1500);
                typeText("You're totally pumped to kick some demon butt! Lets go!");
            }
            else
            {
                typeText("Your throat feels scratchy and your blood sugar is low. If only you had grabbed that delicious " + currentRoom.getName() + " in time!");
                player.takeDamage(stateChanges.getSmallChange());
                pause(1500);
                if(death()) return;
            }
        typeText("You stop cold in your tracks, a beautiful woman approaches you... She is " + currentRoom.getFeature() + " that covers her mouth");
        typeText("Beautiful Woman: Please excuse my scarf, I am just so cold");
        pause(1500);
        typeText(player.getPlayerName() + ": We should't be here, we have to go!");
        pause(1500);
        typeText("Beautiful Woman: Wait, " + player.getPlayerName() + ", before we leave, please tell me, do I look pretty?");
        pause(1000);
        typeText("Wait a minute... How did she know your name?");
        pause(3000);
        System.out.println("PRESS 1 to tell the woman that she is pretty, or PRESS 2 to keep running");
        int userChoice9 = getChoice(1, 2, "Don't keep the Lady waiting, " + player.getPlayerName(), "PRESS 1 to tell the woman that she is pretty, or PRESS 2 to ignore her");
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
            typeText( player.getPlayerName() + ": Something's fishy, and it isn't just your breath!");
            typeText("Your suspicions are right! That beautiful woman is actually " + currentRoom.getDemon() + "!!!");
            typeText("You shove the demon aside with all of your strength and leap through the front door");
            pause(1500);
        }
    }
    // Picks winning lyrics based on morale, health, Father's survival or juice, then writes to a file.
    public static void winnerWinner()
    {
        player.setHealth(80);
        player.setMorale(70);
        player.setFatherAlive(false);
        if(player.getMorale()>60 && player.getFatherAlive() == true)
        {
            typeText("You look back inside the doorway to see " + demons[0] + ", " + demons[1] + ", " + demons[2] + " and Mother smiling and waving at you");
            typeText("Your spirit is so high that you won't let those pesky demons keep you apart from Father");
            typeText(player.getPlayerName() + ": " + player.getFathersName() + "? Dad?! PLEASE COME OUT, I NEED YOU" );
            pause(3000);
            typeText(player.getFathersName() + " leaps through the doorway, past the ruthless demons and crashes onto the grass right next to you");
            player.addMorale(stateChanges.getSuperChange());
            typeText("You pull each other into a tearful embrace. You survived... together");
            typeText("Congratulations, " + player.getPlayerName() + "! You survived the nightmare and saved half of your family, (sucks for Mom, though)");
            player.setFatherSaved(true);

        }
        else
        {
        typeText("You fall onto the grass in your garden, with a big THUD");
        typeText(demons[1] + ", " + demons[2] + ", " + demons[0] + " and Mother all smile and wave before the front door slams shut and your house burns down to a crisp");
        typeText("Though you are sad that Father didn't make it, at least you're still living and breathing, " + player.getPlayerName() + ".");
        typeText("You'll probably need a lot of therapy though...");
        pause(1000);
        typeText("Congratulations... I think?");
        }

        typeText("WINNER WINNER WINNER");
        System.out.println("====================================================");
        System.out.println("                   WINNING STATS                 ");
        System.out.println("====================================================");
        System.out.println("                    Health: " +player.getHealth());
        System.out.println("                    Morale: " + player.getMorale());
        System.out.println("                  Hits taken: " + player.getHitsTaken());
        System.out.println("              No. of juices chugged: " + juice.getChugged());
        System.out.println("                   Health boosts: " + player.getHealthBoosts());
        System.out.println("                 Juice collected?: " + juice.getCollected());
        System.out.println("                   Morale hits: " + player.getMoralePenalty());
        System.out.println("                   Morale boosts: " + player.getMoraleBoosts());
        System.out.println("                   Father saved?: " + player.getFatherSaved());
        System.out.println("====================================================");
    
        horrorSongWinner();
    }
    // This method is to insert a typewriter effect for the program resembling arcade-style horror text by printing text character by character.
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
    // this method is to insert a pausing effect for console text to build suspense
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
    // Tries to read a number from the user and loops until it is a valid choice in range
    public static int getChoice(int min, int max, String retryMessage, String promptMessage)
    {
        int choice = 0;
        boolean valid = false;
        while(!valid)
        {
            try
            {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if(choice >= min && choice <=max)
                {
                    valid = true;
                }
                else
                {
                    typeText(retryMessage);
                    System.out.println();
                    pause(1000);
                    System.out.println(promptMessage);
                }
            }
            catch(NumberFormatException e)
            {
                typeText(retryMessage);
                System.out.println();
                pause(1000);
                System.out.println(promptMessage);
            }
        }
        return choice;
    }
    // method runs the death sequence and stops the game when it is called.
    public static boolean death()
    {
        if(player.getHealth() <=0)
        {
            player.setAlive(false);
            typeText(player.getPlayerName() + ", stay with me...");
            typeText(player.getPlayerName() + "...?");
            pause(1500);
            typeText("GAME OVER");
            System.out.println("====================================================");
            System.out.println("                   AUTOPSY REPORT                   ");
            System.out.println("====================================================");
            System.out.println("                    Health: " +player.getHealth());
            System.out.println("                    Morale: " + player.getMorale());
            System.out.println("                  Hits taken: " + player.getHitsTaken());
            System.out.println("              No. of juices chugged: " + juice.getChugged());
            System.out.println("                   Health boosts: " + player.getHealthBoosts());
            System.out.println("                 Juice collected?: " + juice.getCollected());
            System.out.println("                   Morale hits: " + player.getMoralePenalty());
            System.out.println("                   Morale boosts: " + player.getMoraleBoosts());
            System.out.println("                   Father saved?: " + player.getFatherSaved());
            System.out.println("====================================================");
            
            horrorSongLoser();
            
            return true;
        }
        return false;
    }
    public static void horrorSongWinner()
    {
        String song;
        if(player.getMorale() >= 80 && player.getFatherAlive())
        {
            song = "Mother turned into a demon but you had no fear, \n"
            + "Childhood home transformed into hell, but you saved someone dear, \n"
            + "Your bravery was outstanding in the face of deathly ghouls, \n"
            + "Luckily father grabbed your uniform, you still need to go to school! \n";
        }
        else if(player.getHealth() >= 80 && !player.getFatherAlive())
        {
            song = "You looked out for yourself and I do not blame you \n"
            + "You watched Mother eat Father, you did what you had to do \n"
            + "Those demons may be tormenting him but at least you're out scott free \n"
            + "You made very smart decisions, celebrate, you're very healthy! \n";
        }
        else if(juice.getCollected() == true)
        {
            song = "Refreshing, sweet and tangy, yes that juice packed a punch \n"
            + "Gave you the strength to face those demons, its like you had a hunch \n"
            + "That the liquid was important in this tricky game \n"
            + "I'm very glad that you played with me, yes I'm glad you came \n";
        }
        else
        {
            song = "Your time here was pretty meh, sorta unremarkable \n"
            + "You played the game safely from the moment you sat at the table \n"
            + "But I still enjoyed your company, you're a pretty cool girl/guy \n"
            + "Just remember not to panic if you see Mother from the corner of your eye \n";
        }
        saveHorrorSong("winner_song.txt", song);
    }
    // Picks losing lyrics based on low morale, missed juice or extra health boosts, then writes to file.
    public static void horrorSongLoser()
    {
        String song;
        if(player.getMorale() < 30)
        {
            song = "You made a string of bad decisions, yes you could've done better \n"
            + "Your confidence was low from the start, you were not a go-getter \n"
            + "Perhaps you could have won, if you believed it in your heart \n"
            + "I tried my best to be supportive, yes I played my part \n";
        }
        else if(juice.getCollected() != true)
        {
            song = "Why didn't you grab the juice when you had the chance? \n"
            + "It could have saved you from your death, perhaps Mother's stare kept you in a trance \n"
            + "And now we lay you to rest, know you're in a better place \n"
            + "I will miss you now you're gone, I hope for better days \n";
        }
        else if(player.getHealthBoosts() > 3)
        {
            song = "It's pretty strange that you lost, you had plenty health boosts \n"
            + "Did you fall for the demons' tricks or did you just have nothing to lose? \n"
            + "Perhaps you need to recalibrate and go back to the drawing board \n"
            + "You've got real potential to beat these demons, look at how good you scored! \n";
        }
        else
        {
            song = "A pretty unremarkable dealth, did you even try? \n"
            + "Just went along with the flow, you're a safe kinda guy, \n"
            + "But my game doesn't simply reward common sense, maybe thats a reflection of me \n"
            + "My game rewards selflessness, violence and bravery \n";
        }
        saveHorrorSong("loser_song.txt", song);
    }
    public static void saveHorrorSong(String filename, String song)
    {
        FileWriter myWriter = null;
        try
        {
            // create the file
            File myFile = new File(filename);
            if(myFile.createNewFile())
            {
                typeText("File created");
            }
            else
            {
                typeText("File already exists");
            }
            // write to the file
            myWriter = new FileWriter(myFile);
            myWriter.write(song);
            System.out.println("Horror song saved to " + filename);
        }
        catch(IOException e)
        {
            System.out.println("Oh horror... an error occured while saving the file...");
        }
        finally
        {
            if(myWriter != null)
            {
                try
                {
                    myWriter.close();
                }
                catch(IOException e)
                {
                    System.out.println("The horror! An error occured while closing the file. ");
                }
            }
        }
    }
}
