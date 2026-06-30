package org.uob.a1;

public class Inventory {

    public String[] inventory;
    public final int MAX_ITEMS = 10;
    public int currentItems = 0;

/* Constructor Method below:
- No arguments passed in
- Initialising the inventory array with size of MAX_ITEMS
- Creating a for loop to fill all spaces of inventory with blank space; an initially empty inventory
*/
    
    public Inventory()
    {
        this.inventory = new String[MAX_ITEMS];
        for(int i = 0; i < MAX_ITEMS; i++)
        {
            inventory[i] = "";
        }
    }

/* addItem Method below:
- Takes the item that needs to be added as an argument
- Checking if the player's inventory is full
- If not, the item is added to the first empty space in the array
- If so, a return message is displayed to the player and the item cannot be picked up
*/
    public void addItem(String item)
    {
        if(currentItems != MAX_ITEMS)
        {
            for(int i = 0; i < MAX_ITEMS; i++)
            {
                if(inventory[i] == "")
                {
                    inventory[i] = item;
                    currentItems +=1;
                    break;
                }
                else if((i==MAX_ITEMS-1) && (inventory[i] != ""))
                {
                    System.out.println("Inventory is full. Cannot pick up item");
                }
            }
          }
    }

/* hasItem Method below:
- String item passed in as an argument
- Declaring an integer x to be 0
- Iterating through the player's inventory and checking if they have the given item
- The position of the item is returned, if the player has the item
- -1 is returned, if the player does not have the item
*/

    public int hasItem(String item)
    {
        int x = 0;
        for(int i = 0; i < MAX_ITEMS; i++)
        {
            if(inventory[i] == item)
            {
                x = i;
                break;
            }
            else
            {
                x = -1;
            }
        }
        return x;
    }

/* removeItem Method below:
- Item that needs to be removed is passed in as an argument
- Iterating through the inventory array until the item is found
- The item will then be replaced with blank space
- All items after the blank space will be shifted one place to the left, so that there are no empty spaces within the array
*/

    public void removeItem(String item)
    {
        for(int i = 0; i < MAX_ITEMS; i++)
        {
            if(inventory[i] == item)
            {
                inventory[i] = "";
                currentItems -= 1;
                if(inventory[i+1] != "")
                // if(i != MAX_ITEMS-1)
                {
                    for(int j = i+1, count = 0; count < MAX_ITEMS-1; count++)
                    {
                        inventory[i+count] = inventory[j+count];
                        inventory[j+count] = "";
                    }
                }
                break;
            }
        }
    }

/* displayInventory Method below:
- No arguments passed in
- Converting the inventory array into an inventoryString String, by iterating and concatinating all items to the new String
- There must be a blank space following each item (including the final item), which is accounted for
- Return value of inventoryString, which can be used to display the player's current inventory to the player
*/

    public String displayInventory()
    {
        String inventoryString = "";
        for(int i = 0; i < MAX_ITEMS; i++)
        {
            if(inventory[i] != "")
            {
                inventoryString = inventoryString + inventory[i] + " ";
            }
        }
        return inventoryString;
    }
}