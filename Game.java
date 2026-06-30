package org.uob.a1;

import java.util.Scanner; 

public class Game {  
    
    public static void main(String args[]) {

        Scanner inputDevice = new Scanner(System.in);
        boolean isPlaying = true;

        System.out.println("You wake up panting. Disorientated. You remember nothing. As your eyes adjust to the darkness, you find yourself in a small box-like room." + "\n" + "\n" + "You stand up. The room is too small to move; there is only a chair, a desk, and a locked door.");

// Declaring position objects for each room / starting position of the player:
        
        Position room1Position = new Position(0,0);
        Position room2Position = new Position(0,5);
        Position room3Position = new Position(1,5);
        Position room4Position = new Position(2,6);
        Position room5Position = new Position(3,8);
        Position finalRoomPosition = new Position(4,9);
        Position hallway1Position = new Position(0,4);
        Position hallway2Position = new Position(2,5);
        Position hallway3Position = new Position(3,7);
        Position chamber1Position = new Position(3,6);

        Position playerPosition = room1Position;

// Declaring room objects:

        Room room1 = new Room("startingRoom", "A dark, box-like room with a chair, desk, and a locked door", 'S', room1Position);
        Room hallway1 = new Room("hallway1", "A long-dark stretch of hallway. There is a sticky substance oozing slowly from the ground. Blood, perhaps?..." , 'h', hallway1Position);
        Room room2 = new Room("smallRoom", "The small door has locked behind you. There is no visible exit, only what looks to be a beaker of liquid on the ground", 'R', room2Position);
        Room room3 = new Room("storageRoom", "There is rubble on the ground around you. The room appears to have been used for storage. There is an old uniform, a mop, a conveniently placed dagger, and an open passage to your East", 'T', room3Position);
        Room hallway2 = new Room("hallway2", "The hallway is thin and spans one of two-relevant directions: North and South. It is lighter towards the north, yet you feel oddly compelled to go south...", 'h', hallway2Position);
        Room room4 = new Room("laboratory", "The laboratory is huge and stretches out far. There are many chemicals that look unsafe to touch. There is a small-red button at the far end of the lab", 'L', room4Position);
        Room chamber1 = new Room("decontamination chamber", "The chamber is long and thin. East is the only way onwards. It smells like living death", 'C', chamber1Position);
        Room hallway3 = new Room("hallway3", "A tall door is to your north and there is a lever to your side. The hallway is thinner than the others', almost as if the walls are closing in on you...", 'h', hallway3Position);
        Room room5 = new Room("windowRoom", "As your eyes adjust once again to the darkness, you notice a pillar of light in the otherwise empty room. It seems to be coming from a window in the room. Other than the window, there is a suitcase at the centre of the room. In perfect condition, but left for a reason...", 'W', room5Position);
        Room finalRoom = new Room("simulationRoom", "You are outside. Finally free... All around you is a perfect scene. Flowers, trees, burning sunshine, and best of all... freedom... there are no items around, only infinite paths for you to go to", 'I', finalRoomPosition);


        Inventory playerInventory = new Inventory();
        // Declaring an Inventory object, to be used by the player

        Score playerScore = new Score(0);
        // Declaring a Score object, to be used by the player


        Map gameMap = new Map(10,10);
        // Declaring a Map object, to be used by the player 
        
        Room currentRoom = room1;
        boolean inARoom = true;
        boolean drawOpen = false;
        int southCount = 0;
        boolean northPath = false;
        boolean doorOpen = false;

        while(isPlaying)
        {
            System.out.print(">> ");
            String playerAction = inputDevice.nextLine();

// All grouped code for when a player is in a room:

            if(inARoom)
            {
                if(playerAction.equals("look"))
                {
                    System.out.println(currentRoom.getDescription());
                }
// Room #1 Code:

                else if(playerAction.equals("look chair") && (currentRoom == room1))
                {
                    System.out.println("The chair creaks as it struggles to keep balance... like one of its legs was savagely knawed off... it is of no use now...");
                }
                else if(playerAction.equals("look desk") && (currentRoom == room1))
                {
                    System.out.println("The desk is old and rotting. There is a drawer that is partially open");
                }
                
                else if(playerAction.equals("open drawer") && (currentRoom == room1))
                {
                    System.out.println("Dust fills the air. There lies a small, jet-black key witihin the drawer");
                    drawOpen = true;
                }
                else if(playerAction.equals("take key") && (currentRoom == room1) && (drawOpen == true))
                {
                        System.out.println("You take the key. You feel a cold, icy presence watching you... ");
                        playerInventory.addItem("key");
                        drawOpen = false;
                }
                else if(playerAction.equals("look door") && (currentRoom == room1))
                {
                    System.out.println("The door is reinforced steel. It is oddly clean with a small keyhole exposed");
                }
                else if(playerAction.equals("use key") && (currentRoom == room1) && (playerInventory.hasItem("key") != -1))
                {
                    System.out.println("The key turns stiffly in the keyhole. The door creaks as it opens and you feel a chill creap up your spine. You emerge into a dark corridor. You are baricaded from all sides apart from your South");
                    playerScore.visitRoom();
                    playerScore.solvePuzzle();
                    gameMap.placeRoom(room1.getPosition(), room1.getSymbol());
                    System.out.print(">> ");
                    String playerAction2 = inputDevice.nextLine();
                    if(playerAction2.equals("move south"))
                    {
                        System.out.println("You move South. You emerge into a long hallway. There is a single-danging light at the South end of the hallway...");
                        inARoom = false;
                        currentRoom = hallway1;
                        playerPosition = hallway1Position;
                    }
                }

// Room #2 Code:

                else if(playerAction.equals("look beaker") && (currentRoom == room2))
                {
                    System.out.println("The beaker is cracked, yet no liquid is pouring out. A small sphere lies at the top");
                }
                else if(playerAction.equals("look sphere") && (currentRoom == room2))
                {
                    System.out.println("The sphere reveals itself to be an eyeball. Bloodshot and unmoving. Staring at you...");
                }
                else if(playerAction.equals("take eyeball") && (currentRoom == room2))
                {
                    System.out.println("You take the eyeball and the floor caves beneath you. It crumbles and you fall to a lower level");
                    playerInventory.addItem("eyeball");
                    playerScore.visitRoom();
                    gameMap.placeRoom(room2.getPosition(), room2.getSymbol());
                    currentRoom = room3;
                    playerPosition = room3Position;
                }

// Room #3 Code: 

                else if(playerAction.equals("look uniform") && (currentRoom == room3))
                {
                    System.out.println("The uniform is tattered and filthy. A sleeve has been violently teared off and there are claw marks across its chest");
                }
                else if(playerAction.equals("look mop") && (currentRoom == room3))
                {
                    System.out.println("It's a mop. Too long to carry around");
                }
                else if(playerAction.equals("look dagger") && (currentRoom == room3))
                {
                    System.out.println("An unused dagger. It gleams in the dim light. You think you see a figure reflecting in the metal, but you must be imagining things...");
                }
                else if(playerAction.equals("take dagger") && (currentRoom == room3))
                {
                    System.out.println("You take the dagger, careful not to cut yourself with it");
                    playerInventory.addItem("dagger");
                }
                else if(playerAction.equals("move east") && (currentRoom == room3))
                {
                    playerScore.visitRoom();
                    inARoom = false;
                    gameMap.placeRoom(room3.getPosition(), room3.getSymbol());
                    currentRoom = hallway2;
                    playerPosition = hallway2Position;
                    System.out.println("You move east and exit the room, emerging in a hallway. You are given 2 paths - either north or south");
                } 

// Room #4 Code:

                else if(playerAction.equals("look button") && (currentRoom == room4))
                {
                    System.out.println("Amidst the cracked beakers and test tubes, there is a shining red button. There is nothing in your path and it is ready to be pressed");
                }
                else if(playerAction.equals("press button") && (currentRoom == room4))
                {
                    System.out.println("The button was stiff and overused. It took much effort to press it fully. A small keypad suddenly reveals itself from seemingly nowhere. Has it really been here all this time?");
                }
                else if(playerAction.equals("look keypad") && (currentRoom == room4))
                {
                    System.out.println("The keypad has a carved code on it. 5 digits. S, h, R, T and what appears to be a lowercase n, but it is difficult to make out... You recognise the symbols, but from where?");
                }
                else if(playerAction.equals("use keypad") && (currentRoom == room4))
                {
                    System.out.println("The keypad stares at you, almost as if alive. This is your only path through, and you must get the code right...");
                    System.out.print(">> ");
                    String playerAction2 = inputDevice.nextLine();
                    if(playerAction2.equals("ShRTh"))
                    {
                        playerScore.visitRoom();
                        playerScore.solvePuzzle();
                        gameMap.placeRoom(room4.getPosition(), room4.getSymbol());
                        inARoom = false;
                        currentRoom = chamber1;
                        playerPosition = chamber1Position;
                        System.out.println("You correctly enter the code and a passage opens. It appears to be some kind of decontamination chamber. You enter and are shut in the dark... The only sound is your breath... and the faint pants of another... the only way onwards is east");
                    }
                    else
                    {
                        System.out.println("The keypad flashes red. Incorrect. Your heart drops. Nothing happens, but you know time is of the essence...");
                    }
                }
                    

// Room #5 Code:

                else if(playerAction.equals("look window") && (currentRoom == room5))
                {
                    System.out.println("The window shows it's sunny outside. If your eyes could hear music, this would be it. The window is tough. You will need something strong to break it with");
                }
                else if(playerAction.equals("look suitcase") && (currentRoom == room5))
                {
                    System.out.println("The suitcase has a zipper to open its single compartment. It glimmers from the window's sunlight. You feel oddly calm...");
                }
                else if(playerAction.equals("use zipper") && (currentRoom == room5))
                {
                    System.out.println("You open the suitcase and find an assortment of items. The only one of relevance is a large rock of some kind...");
                    System.out.print(">> ");
                    String playerAction2 = inputDevice.nextLine();
                    if(playerAction2.equals("take rock"))
                    {
                        System.out.println("You add the rock to your inventory");
                        playerInventory.addItem("rock");
                    }
                    else
                    {
                        System.out.println("The zipper closes, as if of its own will. You are, once again, put back on-edge...");
                    }
                }
                else if((playerAction.equals("use rock")) && (playerInventory.hasItem("rock") != -1) && (currentRoom == room5))
                {
                    playerScore.visitRoom();
                    playerScore.solvePuzzle();
                    gameMap.placeRoom(room5.getPosition(), room5.getSymbol());
                    playerScore.solvePuzzle();
                    currentRoom = finalRoom;
                    playerPosition = finalRoomPosition;
                    System.out.println("You use the rock and break the window with great effort. Shards fly across the room and one narrowly misses your neck, as if by fate. This is your way out. This is your escape... You can now use the window to escape. Hello world...");
                }

// Final Room Code:

                else if((currentRoom == finalRoom) && (playerAction.indexOf("move") == 0))
                {
                    System.out.println("You attempt to move. You are unable to. You are frozen to the spot..." + "\n" + "\n" + "A figure appears... finally you can see it in the light. You had a feeling that someone... or something... had been watching you, and here it is... Claws drenched in blood, skin thinly stretched over bone. Humanoid-looking, but not human. Surely some kind of failed experiment..." + "\n" + "It takes a step forward. The sunlight dims and your freedom is short-lived. The surroundings are revealed to have been a mere simulation, and now the figure is approaching you... drool pouring from its always-open mouth... You have few options... You need to think on your feet...");
                    System.out.print(">> ");
                    String playerAction2 = inputDevice.nextLine();
                    if((playerAction2.equals("throw rock")) && (playerInventory.hasItem("rock") != -1))
                    {
                        System.out.println("You throw the rock at the figure. It stumbles back briefly, but only picks up the pace as it edges further towards you...");
                        playerScore.solvePuzzle();
                        System.out.println("However, the stumble let you see an opening... a weakness... a cluster of nerve endings on its elbow... As it comes closer you realise that your only hope is to stab it with something...");
                        System.out.println(">> ");
                        String playerAction3 = inputDevice.nextLine();
                        if(playerAction3.equals("use dagger") && (playerInventory.hasItem("dagger") != -1))
                        {
                            System.out.println("Your dagger sinks into the creature's weakpoint. It stumbles and retches, clearly feeling pain. It curls over, expells a kind of black sludge and collapses. You take this opportunity to run. You don't look back. You keep running. No time to think. No time to breathe. You manage to reach what seems like the outside world, but is this another simulation? With no choice, you step forwards, into the unkown...");
                            playerScore.solvePuzzle();
                            playerScore.visitRoom();
                            isPlaying = false;
                            System.out.println(playerScore.getScore());
                        }
                        else
                        {
                            System.out.println("You picked the wrong decision... the figure charges at you and tackles you to the ground... After a brief struggle you feel your final breath leave your lungs..." + "\n" + "\n" + "Game Over");
                            isPlaying = false;
                            System.out.println(playerScore.getScore());
                        }
                            
                    }
                    else if((playerAction2.equals("use dagger")) && (playerInventory.hasItem("dagger") != -1))
                    {
                        System.out.println("You use your dagger to attack the figure. It manages to graze it, but the figure is still coming... now with more malice... The dagger's impact allowed you to notice a weak point on-top of the creature's head. It is too far to reach with the dagger. If only you had a projectile-like object to use...");
                        playerScore.solvePuzzle();
                        System.out.println(">> ");
                        String playerAction3 = inputDevice.nextLine();
                        if(playerAction3.equals("throw rock") && (playerInventory.hasItem("rock") != -1))
                        {
                            System.out.println("You launch the rock and strike true at the figure's weakpoint. It appears to bleed a strange-green fluid. Using your chance, you run back through endless rooms, that thing still on your tail. Closer. Closer. Closer... The world goes dark, and then you awake in a peaceful town. Your town. Your home, but is this another simulation? With no choice, you step forwards, into the unkown...");
                            playerScore.solvePuzzle();
                            playerScore.visitRoom();
                            isPlaying = false;
                            gameMap.placeRoom(finalRoom.getPosition(), finalRoom.getSymbol());
                            System.out.println("Final Score: " + playerScore.getScore());
                        }
                        else
                        {
                            System.out.println("You picked the wrong decision... the figure charges at you and tackles you to the ground... After a brief struggle you feel your final breath leave your lungs..." + "\n" + "\n" + "Game Over");
                            isPlaying = false;
                            gameMap.placeRoom(finalRoom.getPosition(), finalRoom.getSymbol());
                            System.out.println("Final Score: " + playerScore.getScore());
                        }
                            
                    }
                    else
                    {
                        System.out.println("You picked the wrong decision... the figure charges at you and tackles you to the ground... After a brief struggle you feel your final breath leave your lungs..." + "\n" + "\n" + "Game Over");
                        isPlaying = false;
                        gameMap.placeRoom(finalRoom.getPosition(), finalRoom.getSymbol());
                        System.out.println("Final Score: " + playerScore.getScore());
                    }
                }

// General Code for all rooms:

                else if(playerAction.equals("inventory"))
                {
                    System.out.println("Inventory List: " + playerInventory.displayInventory());
                }
                else if((playerAction.equals("look key")) && (playerInventory.hasItem("key") != -1))
                {
                    System.out.println("The jet black key looks to be an ordinary key. No strange runes or markings. Only an odd scent, but so subtle only a trained dog could use it for tracking. It was clearly left with purpose...");
                }
                else if((playerAction.equals("look dagger")) && (playerInventory.hasItem("dagger") != -1))
                {
                    System.out.println("The dagger is sharp to the touch. On closer inspection, the dagger reads a message: 'Always wa...', with the last part scratched out with time");
                }
                else if((playerAction.equals("look eyeball")) && (playerInventory.hasItem("eyeball") != -1))
                {
                    System.out.println("You stare at the eyeball. It stares back. It is bloodshot and sticky, but cleanly severed and purposefully left in-tact. This was done with precision. Clearly a talented artist's work. Horrific and gruesome, but beautiful nevertheless...");
                }
                else if((playerAction.equals("look rock")) && (playerInventory.hasItem("rock") != -1))
                {
                    System.out.println("The rock is bulky and solid. No signs of weakness. It is heavy, but can be used as a projectile when the time calls for it...");
                }
                else if(playerAction.equals("score"))
                {
                    System.out.println("Current Score: " + playerScore.getScore());
                }
                else if(playerAction.equals("map"))
                {
                    System.out.println(gameMap.display());
                }
                else if(playerAction.equals("position"))
                {
                    System.out.println("Player's current X Position = " + (playerPosition.getX() + 1));
                    System.out.println("Player's current Y Position = " + (playerPosition.getY() + 1));
                }
                else if(playerAction.equals("help"))
                {
                    System.out.println("Possible commands are: <look>, <move direction>, <look feature>, <open feature>, <press feature>, <pull feature>, <look item>, <use item>, <throw projectile item>, <position>, <help>, <inventory>, <map>, <score>, <quit>");
                }
                else if(playerAction.equals("quit"))
                {
                    isPlaying = false;
                    System.out.println("Game over");
                }
            }

// All grouped code for when a player is in an area that is treated as a room, but is a different type of area:

            else
            {
                if(playerAction.equals("look"))
                {
                    System.out.println(currentRoom.getDescription());
                }

// Hallway #1 Code:

                else if(playerAction.equals("move south") && (currentRoom == hallway1))
                {
                    if(southCount == 2)
                    {
                        System.out.println("You reach the end of the hallway. There is a hanging light bulb above you and a small door in-front of you...");
                    }
                    else
                    {
                        System.out.println("You move further south. Closer to the light. It is like the hallway never ends...");
                        southCount += 1;
                    }
                }
                else if(playerAction.equals("look light bulb") && (southCount == 2) && (currentRoom == hallway1))
                {
                    System.out.println("The light bulb has no power source... It flickers as you inspect it. Between the flickers you see the outline of a person... who vanishes alongside the flickering... You are being watched.");
                }
                else if(playerAction.equals("look door") && (southCount == 2) && (currentRoom == hallway1))
                {
                    System.out.println("The door is unlocked, but closed. The voices in your head urge you to open it...");
                }
                else if(playerAction.equals("open door") && (southCount == 2) && (currentRoom == hallway1))
                {
                    playerScore.visitRoom();
                    gameMap.placeRoom(hallway1.getPosition(), hallway1.getSymbol());
                    inARoom = true;
                    currentRoom = room2;
                    playerPosition = room2Position;
                    System.out.println("You open the door, unable to shake the feeling that you are being watched, entering the room...");
                }

// Hallway #2 Code:

                else if(playerAction.equals("move north") && (currentRoom == hallway2))
                {
                    System.out.println("You move north. The hallway stretches on to a larger space. There is a door ahead");
                    northPath = true;
                }
                else if(playerAction.equals("move south") && (currentRoom == hallway2))
                {
                    System.out.println("You move south. The darkness consumes you. A figure stands dorment at a dead-end. You can either run or use a weapon (if you have one)... The figure awaits your decision with much anticipation...");
                    System.out.print(">> ");
                    String playerAction2 = inputDevice.nextLine();
                    if(playerAction2.equals("run"))
                    {
                        System.out.println("You try to run but are frozen to the spot. A long-outstretched claw extends to your chest... reaching... grabbing... digging into your skin... It was over? - You are suddenly back to the path intersection. Perhaps a second chance? - Choose north or south");
                    }
                    else if(playerAction2.equals("use dagger") && playerInventory.hasItem("dagger") != -1)
                    {
                            System.out.println("You use your dagger and manage to slash the creature's claws away from you. You squint in the darkness and seem to catch a smirk, before it vanishes into the shadows... In fear, you move back to the cross-path, determined to head north");
                    }
                    else
                    {
                        System.out.println("Not a valid option. You suddenly return to the cross-paths. An icy breath now looms over your shoulder...");
                    }
                }
                else if(playerAction.equals("look door") && (northPath = true) && (currentRoom == hallway2))
                {
                    System.out.println("The door has no handle and no keyhole. However, there is a futuristic-looking scanner to the left of the door");
                }
                else if(playerAction.equals("look scanner") && (northPath = true) && (currentRoom == hallway2))
                {
                    System.out.println("The scanner is visually-activated. It looks like a valid worker needs to present an eye to the scanner...");
                }
                else if(playerAction.equals("use eyeball") && (northPath = true) && (playerInventory.hasItem("eyeball") != -1))
                {
                    playerScore.visitRoom();
                    playerScore.solvePuzzle();
                    gameMap.placeRoom(hallway2.getPosition(), hallway2.getSymbol());
                    northPath = false;
                    inARoom = true;
                    currentRoom = room4;
                    playerPosition = room4Position;
                    System.out.println("You present the unmoving-bloodshot eye to the scanner. A silence fills the room, followed by a loud beep, and a sliding door opening. You enter and find yourself in a large laboratory room");
                }

// Chamber #1 Code:

                else if(playerAction.equals("move east") && (currentRoom == chamber1))
                {
                    playerScore.visitRoom();
                    inARoom = false;
                    currentRoom = hallway3;
                    playerPosition = hallway3Position;
                    System.out.println("You move east and trigger a motion sensor. Foreceful blows of air overwhlem you from all sides, but nothing hits you harder than the drop in your heart when the lights switched on. From utter darkness to blinding brightness... The chamber opens ahead and you follow through to reach another hallway. It is small. There is a door to the north and a lever on the wall beside you");
                }

// Hallway #3 Code:

                else if(playerAction.equals("look lever") && (currentRoom == hallway3))
                {
                    if(doorOpen == false)
                    {
                        System.out.println("The lever must be the only way out. It looks like it would take 2 hands to pull... or 1 very large one...");
                    }
                    else if(doorOpen == true)
                    {
                        System.out.println("The lever is down and unmoving, though you still take a long glance to make sure");
                    }
                }
                else if(playerAction.equals("look door") && (currentRoom == hallway3))
                {
                    System.out.println("The door taunts you. You have a feeling you are approaching the end, but question how you will even escape...");
                }
                else if(playerAction.equals("move north") && (currentRoom == hallway3) && (doorOpen == false))
                {
                    System.out.println("The door cannot be opened. You feel sick to your stomach. You need to get out");
                }
                else if(playerAction.equals("pull lever") && (currentRoom == hallway3) && (doorOpen == false))
                {
                    System.out.println("The lever creaks as it is stiffly pulled... combwebs wrap around your hands. The door to your north opens a crack. Slight, but thin enough for you to fit through");
                    playerScore.solvePuzzle();
                    doorOpen = true;
                }
                else if(playerAction.equals("move north") && (currentRoom == hallway3) && (doorOpen == true))
                {
                    doorOpen = false;
                    playerScore.visitRoom();
                    gameMap.placeRoom(hallway3.getPosition(), hallway3.getSymbol());
                    inARoom = true;
                    currentRoom = room5;
                    playerPosition = room5Position;
                    System.out.println("You move north through the open door, your breath trembeling and your hands shaking as you walk. You emerge into another room. Filled with a strange gas. You feel light-headed as you enter and scan the room for a way through");
                }

// General code for non-room Areas:

                else if(playerAction.equals("inventory"))
                {
                    System.out.println("Inventory List: " + playerInventory.displayInventory());
                }
                else if((playerAction.equals("look key")) && (playerInventory.hasItem("key") != -1))
                {
                    System.out.println("The jet black key looks to be an ordinary key. No strange runes or markings. Only an odd scent, but so subtle only a trained dog could use it for tracking. It was clearly left with purpose...");
                }
                else if((playerAction.equals("look dagger")) && (playerInventory.hasItem("dagger") != -1))
                {
                    System.out.println("The dagger is sharp to the touch. On closer inspection, the dagger reads a message: 'Always wa...', with the last part scratched out with time");
                }
                else if((playerAction.equals("look eyeball")) && (playerInventory.hasItem("eyeball") != -1))
                {
                    System.out.println("You stare at the eyeball. It stares back. It is bloodshot and sticky, but cleanly severed and purposefully left in-tact. This was done with precision. Clearly a talented artist's work. Horrific and gruesome, but beautiful nevertheless...");
                }
                else if((playerAction.equals("look rock")) && (playerInventory.hasItem("rock") != -1))
                {
                    System.out.println("The rock is bulky and solid. No signs of weakness. It is heavy, but can be used as a projectile when the time calls for it...");
                }
                else if(playerAction.equals("score"))
                {
                    System.out.println("Current Score: " + playerScore.getScore());
                }
                else if(playerAction.equals("map"))
                {
                    System.out.println(gameMap.display());
                }
                else if(playerAction.equals("position"))
                {
                    System.out.println("Player's current X Position = " + (playerPosition.getX() + 1));
                    System.out.println("Player's current Y Position = " + (playerPosition.getY() + 1));
                }
                else if(playerAction.equals("help"))
                {
                    System.out.println("Possible commands are: <look>, <move direction>, <look feature>, <open feature>, <press feature>, <pull feature>, <look item>, <use item>, <throw projectile item>, <position>, <help>, <inventory>, <map>, <score>, <quit>");
                }
                else if(playerAction.equals("quit"))
                {
                    isPlaying = false;
                    System.out.println("Game over");
                }
            }
        }
    }
}