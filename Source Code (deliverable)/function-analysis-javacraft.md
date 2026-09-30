# Main game loop

## Pseudocode

```cpp (this is not cpp code, but its similar, so formating makes sense)
  void startGame()
  {
    WHILE (true)
      clearScreen()
      displayLegend()
      displayWorld()
      displayInventory()
      READ command

      SWITCH (command)
        CASE "w", "a", "s", "d":
          movePlayer(command)
        CASE "m":
          mineBlock()
        CASE "p":
          READ blockType
          placeBlock(blockType)
        CASE "c":
          displayCraftingRecipes()
          READ recipe
          craftItem(recipe)
        CASE "i":
          interactWithWorld()
        CASE "save":
          READ fileName
          saveGame(fileName)
        CASE "load":
          READ fileName
          loadGame(fileName)
        CASE "look":
          lookAround()
        CASE "unlock":
          unlockMode = true
        CASE "open":
          IF (unlockMode AND crafted AND mined AND moved)
            secretDoorUnlocked = true
            resetWorld()
          ELSE
            PRINT "Invalid passkey. Try again!"
            reset all unlock flags
        CASE "exit":
          PRINT "Exiting the game. Goodbye!"
          RETURN
        DEFAULT:
          PRINT "Invalid input. Please try again."

      IF (unlockMode)
        remember which commands were entered (c, m, move)

      IF (secretDoorUnlocked)
        resetWorld()
        fillInventory()
        secretDoorUnlocked = false
  }
```


# inventoryContains

## Code

```java
public static boolean inventoryContains(int item, int count) {
    int itemCount = 0;
    for (int i : inventory) {
      if (i == item) {
        itemCount++;
        if (itemCount == count) {
          return true;
        }
      }
    }
    return false;
  }
```

## Description

This function return true if there are at least `count` items that are `item` in the `inventory` or false otherwise. It does it by going over all the iteams and counting the correct ones every time checking if it already counted enough items

## Pseudocode

```cpp (this is not cpp code, but its similar, so formating makes sense)
  bool inventoryContains(int item, int count)
  {
    int itemCount = 0
    FOR(each i in inventory)
      IF (i == item)
        itemCount = itemCount + 1
        IF(itemCount == count)
          RETURN true
    RETURN false
  }
```


# craftStick

## Code

```java
  public static void craftStick() {
    if (inventoryContains(WOOD)) {
      removeItemsFromInventory(WOOD, 1);
      addCraftedItem(CRAFTED_STICK);
      System.out.println("Crafted Stick.");
    } else {
      System.out.println("Insufficient resources to craft Stick.");
    }
  }
```

## Description

This function tries to make a `CRAFTED_STICK` if the user has at least 1 piece of `WOOD` and removes this piece of `WOOD` from inventory. It also displays a message whether the crafting was succesfull or player lacks neccessary recources. It acomplishes the goal by calling other functions to do the particular tasks.

## Pseudocode

```cpp (this is not cpp code, but its similar, so formating makes sense)
  void craftStick()
  {
    IF(inventoryContains(WOOD)) 
      removeItemsFromInventory(WOOD, 1)
      addCraftedItem(CRAFTED_STICK)
      PRINT "Crafted Stick.\n"
    ELSE 
      PRINT "Insufficient resources to craft Stick.\n"
  }
```


# generateEmptyWorld

## Code

```java
  private static void generateEmptyWorld() {
    world = new int[NEW_WORLD_WIDTH][NEW_WORLD_HEIGHT];
    int redBlock = 1;
    int whiteBlock = 4;
    int blueBlock = 3;
    int stripeHeight = NEW_WORLD_HEIGHT / 3; // Divide the height into three equal parts

    // Fill the top stripe with red blocks
    for (int y = 0; y < stripeHeight; y++) {
      for (int x = 0; x < NEW_WORLD_WIDTH; x++) {
        world[x][y] = redBlock;
      }
    }

    // Fill the middle stripe with white blocks
    for (int y = stripeHeight; y < stripeHeight * 2; y++) {
      for (int x = 0; x < NEW_WORLD_WIDTH; x++) {
        world[x][y] = whiteBlock;
      }
    }

    // Fill the bottom stripe with blue blocks
    for (int y = stripeHeight * 2; y < NEW_WORLD_HEIGHT; y++) {
      for (int x = 0; x < NEW_WORLD_WIDTH; x++) {
        world[x][y] = blueBlock;
      }
    }
  }
   ```

## Description

First the function creates the array that is used to display the actual world, then defines numerical ID's to the different possible blocks, it is divided in three sections. the functions divides using nested loops every red block at the top, all white blocks in the middle, and all blue blocks at the very bottom.

## Pseudocode

```cpp (this is not cpp code, but its similar, so formating makes sense)
  void generateEmptyWorld()
  {
    world = new grid of size NEW_WORLD_WIDTH x NEW_WORLD_HEIGHT
    int redBlock = 1
    int whiteBlock = 4
    int blueBlock = 3
    int stripeHeight = NEW_WORLD_HEIGHT / 3

    FOR(y from 0 to stripeHeight - 1)
      FOR(x from 0 to NEW_WORLD_WIDTH - 1)
        world[x][y] = redBlock

    FOR(y from stripeHeight to stripeHeight * 2 - 1)
      FOR(x from 0 to NEW_WORLD_WIDTH - 1)
        world[x][y] = whiteBlock

    FOR(y from stripeHeight * 2 to NEW_WORLD_HEIGHT - 1)
      FOR(x from 0 to NEW_WORLD_WIDTH - 1)
        world[x][y] = blueBlock
  }
```
# lookAround

## Code

   ```java
     private static void lookAround() {
    System.out.println("You look around and see:");
    for (int y = Math.max(0, playerY - 1); y <= Math.min(playerY + 1, worldHeight - 1); y++) {
      for (int x = Math.max(0, playerX - 1); x <= Math.min(playerX + 1, worldWidth - 1); x++) {
        if (x == playerX && y == playerY) {
          System.out.print(ANSI_GREEN + "P " + ANSI_RESET);
        } else {
          System.out.print(getBlockSymbol(world[x][y]));
        }
      }
      System.out.println();
    }
    System.out.println();
    waitForEnter();
  }
   ```

## Description

This function enables the player to look around and check the position of nearby ores, it first checks the y coordinates and then the x coordinates, thin displayes the player and lastly all surrounding blocks in xy coordinates all around.

## Pseudocode

```cpp (this is not cpp code, but its similar, so formating makes sense)
    void lookAround() 
    {
      PRINT "You look around and see:"
      FOR (y from max(0, playerY - 1) to min(playerY + 1, worldHeight - 1)) 
        FOR (x from max(0, playerX - 1) to min(playerX + 1, worldWidth - 1))
          IF (x == playerX AND y == playerY)
            PRINT "P" in green
          ELSE 
            PRINT getBlockSymbol(world[x][y])
          
        PRINT new line
      
      PRINT new line
      waitForEnter()
    }
   ```

# displayWorld

## Code

```java
public static void displayWorld() {
      System.out.println("\u001b[36mWorld Map:\u001b[0m");
      int var10002 = worldWidth * 2;
      System.out.println("╔══" + "═".repeat(var10002 - 2) + "╗");

      for(int var0 = 0; var0 < worldHeight; ++var0) {
         System.out.print("║");

         for(int var1 = 0; var1 < worldWidth; ++var1) {
            if (var1 == playerX && var0 == playerY && !inSecretArea) {
               System.out.print("\u001b[32mP \u001b[0m");
            } else if (var1 == playerX && var0 == playerY && inSecretArea) {
               System.out.print("\u001b[34mP \u001b[0m");
            } else {
               System.out.print(getBlockSymbol(world[var1][var0]));
            }
         }

         System.out.println("║");
      }

      var10002 = worldWidth * 2;
      System.out.println("╚══" + "═".repeat(var10002 - 2) + "╝");
   } 
```

## Description

This function first prints the map title "World Map" in a specific color using a color code, then prints out the top world boundary as well as defines the area based on the worldWidth() and worldHeight. This method is essentially the map rendering function where it loops back and forth to create the top, side and middle border.


# getBlockSymbol

## Code

   ```java
   private static String getBlockSymbol(int blockType) {
    String blockColor;
    switch (blockType) {
      case AIR:
        return ANSI_RESET + "- ";
      case WOOD:
        blockColor = ANSI_RED;
        break;
      case LEAVES:
        blockColor = ANSI_GREEN;
        break;
      case STONE:
        blockColor = ANSI_BLUE;
        break;
      case IRON_ORE:
        blockColor = ANSI_WHITE;
        break;
      default:
        blockColor = ANSI_RESET;
        break;
    }
    return blockColor + getBlockChar(blockType) + " ";
  }
   ```

## Description

This function returns the numerical ID for each block into a color display, in the case the block is WOOD, the display on the generated map would return ANSI_RED. In the case that it is air, it terminates the function and moves on, and if the block can't be regognised or is unknown the color will return to defult.


# resetWorld

## Code

   ```java
     private static void resetWorld() {
    generateEmptyWorld();
    playerX = worldWidth / 2;
    playerY = worldHeight / 2;
  }
```

## Description

This function calls upon the generateEmptyWorld() function, it first resets all the blocks in the world border, then resets the players position by placing the player all the way to the left top corner then dividing by two to center the player.

# movePlayer

## Code

   ```java
     public static void movePlayer(String direction) {
    switch (direction.toUpperCase()) {
      case "W":
      case "UP":
        if (playerY > 0) {
          playerY--;
        }
        break;
      case "S":
      case "DOWN":
        if (playerY < worldHeight - 1) {
          playerY++;
        }
        break;
      case "A":
      case "LEFT":
        if (playerX > 0) {
          playerX--;
        }
        break;
      case "D":
      case "RIGHT":
        if (playerX < worldWidth - 1) {
          playerX++;
        }
        break;
      default:
        break;
    }
  }
   ```

## Description

This function movePlayer() is used to move the players position, it breaks down all cases, (up down left right), uses wasd as defined previously, and depending on the case it will move the playerX or playerY up the y axis or around on the x axis.


# resetWorld

## Code

```java
  private static void resetWorld() {
    generateEmptyWorld();
    playerX = worldWidth / 2;
    playerY = worldHeight / 2;
  }
```

## Description

this function generates new Empty world and moves the player to the middle of it


# removeItemsFromInventory

## Code

```java
public static void removeItemsFromInventory(int item, int count) {
    int removedCount = 0;
    Iterator<Integer> iterator = inventory.iterator();
    while (iterator.hasNext()) {
      int i = iterator.next();
      if (i == item) {
        iterator.remove();
        removedCount++;
        if (removedCount == count) {
          break;
        }
      }
    }
  }
```

## Description

This function removes the first min(`count`, number of `item` elements in `inventory`) elements equal to `item` from the inventory. It does it by going over all the `inventory` end deleting elements equal to `item` ending the lool when it goes over all the `inventory` or the number of removed elements hits `count`


# getCraftedItemFromBlockType

## Code

```java
private static int getCraftedItemFromBlockType(int blockType) {
    switch (blockType) {
      case 5:
        return CRAFTED_WOODEN_PLANKS;
      case 6:
        return CRAFTED_STICK;
      case 7:
        return CRAFTED_IRON_INGOT;
      default:
        return -1;
    }
  }
```

## Description

The function takes `blockType` and returns integer responding to constant integer representing a block globally.


# getCraftedItemName

## Code

```java
private static String getCraftedItemName(int craftedItem) {
    switch (craftedItem) {
      case CRAFTED_WOODEN_PLANKS:
        return "Wooden Planks";
      case CRAFTED_STICK:
        return "Stick";
      case CRAFTED_IRON_INGOT:
        return "Iron Ingot";
      default:
        return "Unknown";
    }
  }
```

## Description

Function takes integer `craftedItem` and based on its value it returns string corresponding to the item or `"Unknown"` if the item is not supported.

# placeBlock

## Code

```java
public static void placeBlock(int blockType) {
    if (blockType >= 0 && blockType <= 7) {
      if (blockType <= 4) {
        if (inventory.contains(blockType)) {
          inventory.remove(Integer.valueOf(blockType));
          world[playerX][playerY] = blockType;
          System.out.println("Placed " + getBlockName(blockType) + " at your position.");
        } else {
          System.out.println("You don't have " + getBlockName(blockType) + " in your inventory.");
        }
      } else {
        int craftedItem = getCraftedItemFromBlockType(blockType);
        if (craftedItems.contains(craftedItem)) {
          craftedItems.remove(Integer.valueOf(craftedItem));
          world[playerX][playerY] = blockType;
          System.out.println("Placed " + getCraftedItemName(craftedItem) + " at your position.");
        } else {
          System.out.println("You don't have " + getCraftedItemName(craftedItem) + " in your crafted items.");
        }
      }
    } else {
      System.out.println("Invalid block number. Please enter a valid block number.");
      System.out.println(BLOCK_NUMBERS_INFO);
    }
    waitForEnter();
  }
```

## Description

This function places a block chosen by the player at the player's position. It first checks if `blockType` is a valid block number (0 to 7), if not it prints an error and the list of block numbers. If the number is 0 to 4 it is a normal block, so it checks if the block is in the `inventory`, removes one of it and puts it in `world[playerX][playerY]`. If the number is 5 to 7 it is a crafted item, so it converts it with `getCraftedItemFromBlockType()`, checks if the item is in `craftedItems`, removes one of it and puts it in the world. In both cases it prints a message saying if the block was placed or if the player doesn't have it, and at the end it calls `waitForEnter()`.
