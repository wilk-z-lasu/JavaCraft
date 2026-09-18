We analyzed JavaCraft code and discovered hidden door logic. In order to verify our way of thinking we added this code to the main loop:
```java
System.out.println("unlocked: " + unlockMode);//Mateusz's code
System.out.println("crafting: " + craftingCommandEntered);//Mateusz's code
System.out.println("mining: " + miningCommandEntered);//Mateusz's code
System.out.println("movement: " + movementCommandEntered);//Mateusz's code
System.out.println("open: " + openCommandEntered);//Mateusz's code
```
This and running the game helped us verify our observations and make sure we know how the logic works.

We made sketches of DFA and NFA for the logic of hidden doors.