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
description:
  This function return true if there are at least `count` items that are `item` in the `inventory` or false otherwise. It does it by going over all the iteams and counting the correct ones every time checking if it already counted enough items
pseudocode:
```cpp (this is not cpp code, but its similar, so formating makes sense)
  bool inventoryContains(int item, int count)
  {
    int itemCount = 0
    for (each i in inventory)
    {
      if (i == item)
      {
        itemCount = itemCount + 1
        if(itemCount == count)
        {
          return true
        }
      }
    }
    return false
  }
```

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
description:
  This function tries to make a `CRAFTED_STICK` if the user has at least 1 piece of `WOOD` and removes this piece of `WOOD` from inventory. It also displays a message whether the crafting was succesfull or player lacks neccessary recources. It acomplishes the goal by calling other functions to do the particular tasks. 
pseudocode:
```cpp (this is not cpp code, but its similar, so formating makes sense)
  void craftStick()
  {
    if(inventoryContains(WOOD)) 
    {
      removeItemsFromInventory(WOOD, 1)
      addCraftedItem(CRAFTED_STICK)
      print "Crafted Stick.\n"
    } 
    else 
    {
      print "Insufficient resources to craft Stick.\n"
    }
  }
```

```java
  private static void resetWorld() {
    generateEmptyWorld();
    playerX = worldWidth / 2;
    playerY = worldHeight / 2;
  }
```
describtion:
  this function generates new Empty world and moves the player to the middle of it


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
describtion:
  This function removes the first min(`count`, number of `item` elements in `inventory`) elements equal to `item` from the inventory. It does it by going over all the `inventory` end deleting elements equal to `item` ending the lool when it goes over all the `inventory` or the number of removed elements hits `count`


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
description:
  The function takes `blockType` and returns integer responding to constant integer representing a block globally.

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
description:
  Function takes integer `craftedItem` and based on its value it returns string corresponding to the item or `"Unknown"` if the item is not supported.