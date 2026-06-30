package org.uob.a1;

public class Map {
    private int width;
    private int height;
    final private char EMPTY = '.';
    private char[][] mapArray;

/* Constructor Method below:
- width and height are passed as integer arguments
- Making sure that width and height are up-to-date and are used as class variables
- Declaring the mapArray with width and height that are passed
- Iterating to fill the mapArray with empty spaces in all coordinates of the map; the starting map, before any rooms have been completed/ discovered
*/

    public Map(int width, int height)
    {
        this.width = width;
        this.height = height;
        this.mapArray = new char[width][height];
        for(int y = 0; y < height; y++) {
            for(int x = 0; x < width; x++) {
                mapArray[y][x] = EMPTY;
            }
        }
    }

/* placeRoom Method below:
- Using the get methods from the Position class to get x and y coordinates of the current room
- Altering the '.' character within the map Array, to the given symbol to represent the current room
*/

    public void placeRoom(Position pos, char symbol)
    {
        int xCord = pos.getX();
        int yCord = pos.getY();
        mapArray[xCord][yCord] = symbol;
    }

/* display Method below:
- Defining an empty string
- Iterating through each element of the mapArray and concatinating each character into a String
- After every 10 x-values that the string has, the next will be on a new line, so the map is visually pleasing and makes logical sense for the player
*/

    public String display()
    {
        String mapString = "";
        for(int i = 0; i < width; i++)
        {
            for(int j = 0; j < height; j++)
            {
                mapString = mapString + mapArray[j][i];
            }
            mapString = mapString + "\n";
            
        }
        return mapString;
    }
}