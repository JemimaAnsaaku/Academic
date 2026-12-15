package test;

import characters.Player;
import rooms.Room;
import statechange.StateChanges;

/* 
Unit test runner for core game state and boundary logic, kept
seperate from console Scanner prompts so checks run automatically.
*/
class GameUnitTest {
    // tracks pass/fail counts across all test methods for the final summary output.
    static int passed = 0;
    static int failed = 0;

    static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }

    static void testMoraleBoundary49And50() {
        System.out.println("testMoraleBoundary49And50");

        Player belowThreshold = new Player();
        belowThreshold.setMorale(49);

        Player atThreshold = new Player();
        atThreshold.setMorale(50);

        check("morale 49 is below fight-back threshold 50", belowThreshold.getMorale() < 50);
        check("morale 50 meets fight-back threshold 50", atThreshold.getMorale() >= 50);
    }

    static void testPlayerHealthAndMoraleMethods() {
        System.out.println("testPlayerHealthAndMoraleMethods");

        Player p = new Player();
        p.setHealth(50);
        p.setMorale(50);

        p.takeDamage(20);
        check("takeDamage reduces health to 30", p.getHealth() == 30);
        check("takeDamage increments hitsTaken to 1", p.getHitsTaken() == 1);

        p.addHealth(100);
        check("addHealth caps health at 100", p.getHealth() == 100);

        p.loseMorale(15);
        check("loseMorale reduces morale to 35", p.getMorale() == 35);
        check("loseMorale increments moralePenalty to 1", p.getMoralePenalty() == 1);

        p.addMorale(100);
        check("addMorale caps morale at 100", p.getMorale() == 100);
    }

    static void testStateChangesAndRoom() {
        System.out.println("testStateChangesAndRoom");

        StateChanges changes = new StateChanges();
        check("superChange is 50", changes.getSuperChange() == 50);
        check("bigChange is 25", changes.getBigChange() == 25);
        check("smallChange is 10", changes.getSmallChange() == 10);
        check("tinyChange is 5", changes.getTinyChange() == 5);

        Room room = new Room("juice", "Mother", "Fridge");
        check("room name is juice", room.getName().equals("juice"));
        check("room demon is Mother", room.getDemon().equals("Mother"));
        check("room feature is Fridge", room.getFeature().equals("Fridge"));
    }

    public static void main(String[] args) {
        testMoraleBoundary49And50();
        testPlayerHealthAndMoraleMethods();
        testStateChangesAndRoom();

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed.");
    }
}