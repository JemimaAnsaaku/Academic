package rooms;
/*
Represents a room in the game and tracks its name, demon encounter and main event. Keeping 
the fields private and using getters and setters prevents directly tampering with room data
but also makes it easy to update or swap parts of a room later without rewriting the surrounding game logic.
*/
public class Room 
{
    private String name;
    // Stores the room name that will be displayed to the player during the game
    private String demon;
    // Stores the demon character that will be displayed to the player during the game
    private String feature;
    // Stores the the most notable event that happens to the player during the game
    public Room(String name, String demon, String feature)
    // Declares constructor for Room.
    {
        this.name = name;
        this.demon = demon;
        this.feature = feature;
    }
    // getters and setters keep room state controlled across the game.
    public String getName()
    {
        return this.name;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public String getDemon()
    {
        return this.demon;
    }
    public void setDemon(String demon)
    {
        this.demon = demon;
    }
    public String getFeature()
    {
        return this.feature;
    }
    public void setFeature(String feature)
    {
        this.feature = feature;
    }
    public String toString()
    {
        return "Room: " + name + ", Demon:" + demon + ", Feature: " + feature;
    }

}
