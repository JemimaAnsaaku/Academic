package rooms;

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
