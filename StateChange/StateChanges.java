package statechange;
/*  Holds fixed tiers used to adjust stats or outcomes across game events,
by keeping constants in one place stops them from being changed directly. This
keeps the game consistent and repeatable instead of people casually editing values.
*/
public class StateChanges
{
    private final int superChange = 50, bigChange =25, smallChange = 10, tinyChange = 5;

    public int getSuperChange()
    {
        return superChange;
    }
    public int getBigChange()
    {
        return bigChange;
    }
    public int getSmallChange()
    {
        return smallChange;
    }
    public int getTinyChange()
    {
        return tinyChange;
    }

}
