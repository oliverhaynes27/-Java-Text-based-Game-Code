package org.uob.a1;

public class Position {
    public int x;
    public int y;

/* Constructor Method below:
- Intgers x and y passed in as arguments
- Making sure that x and y are up-to-date and are used as class variables
*/

    public Position(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

/* getX Method below:
- returning the current value of x, to be primarily used for the Map class (Needed to retrieve the coordinates of where to place a specific room)
*/


    public int getX()
    {
        return x;
    }

/* getY Method below:
- returning the current value of y, to be primarily used for the Map class (Needed to retrieve the coordinates of where to place a specific room)
*/

    public int getY()
    {
        return y;
    }
}