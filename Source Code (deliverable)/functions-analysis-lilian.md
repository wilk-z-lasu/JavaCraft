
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
   This function first prints the map title "World Map" in a specific color using a color code, then prints out the top world boundary as well as defines the area based on the worldWidth() and worldHeight. This method is essentially the map rendering function where it loops back and forth to create the top, side and middle border.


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
   This function returns the numerical ID for each block into a color display, in the case the block is WOOD, the display on the generated map would return ANSI_RED. In the case that it is air, it terminates the function and moves on, and if the block can't be regognised or is unknown the color will return to defult.

   ```java
     private static void resetWorld() {
    generateEmptyWorld();
    playerX = worldWidth / 2;
    playerY = worldHeight / 2;
  }
```
   This function calls upon the generateEmptyWorld() function, it first resets all the blocks in the world border, then resets the players position by placing the player all the way to the left top corner then dividing by two to center the player.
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
   First the function creates the array that is used to display the actual world, then defines numerical ID's to the different possible blocks, it is divided in three sections. the functions divides using nested loops every red block at the top, all white blocks in the middle, and all blue blocks at the very bottom.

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
   This function enables the player to look around and check the position of nearby ores, it first checks the y coordinates and then the x coordinates, thin displayes the player and lastly all surrounding blocks in xy coordinates all around.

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
   This function movePlayer() is used to move the players position, it breaks down all cases, (up down left right), uses wasd as defined previously, and depending on the case it will move the playerX or playerY up the y axis or around on the x axis.