package org.uob.a1;

public class Room {
    private String name;
    private String description;
    private char symbol;
    private Position position;

/* Constructor Method below:
- String name and description, character symbol and Position position are passed in as arguments
- Making sure that name, description, symbol and position are up-to-date and are used as class variables
*/

    public Room(String name, String description, char symbol, Position position)
    {
        this.name = name;
        this.description = description;
        this.symbol = symbol;
        this.position = position;
    }

/* getName Method below:
- returns the name of a given room
*/

    public String getName()
    {
        return this.name;
    }

/* getDescription Method below:
- returns the description of a given room
*/

    public String getDescription()
    {
        return this.description;
    }

/* getSymbol Method below:
- returns the symbol of a given room
*/

    public char getSymbol()
    {
        return this.symbol;
    }

/* getPosition Method below:
- returns the position of a given room
*/

    public Position getPosition()
    {
        return this.position;
    }

}