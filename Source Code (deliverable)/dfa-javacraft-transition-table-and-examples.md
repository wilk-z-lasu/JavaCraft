# Transition table

|        | open | unlock | c   | m   | WSAD |
| ------ | ---- | ------ | --- | --- | ---- |
| **q0** | q0   | q1     | q0  | q0  | q0   |
| **q1** | q0   | q1     | q2  | q3  | q4   |
| **q2** | q0   | q2     | q2  | q5  | q6   |
| **q3** | q0   | q3     | q5  | q3  | q7   |
| **q4** | q0   | q4     | q6  | q7  | q4   |
| **q5** | q0   | q5     | q5  | q5  | q8   |
| **q6** | q0   | q6     | q6  | q8  | q6   |
| **q7** | q0   | q7     | q8  | q7  | q7   |
| **q8** | q9   | q8     | q8  | q8  | q8   |
| **q9** | q9   | q9     | q9  | q9  | q9   |

# Explanation

The DFA models the hidden door logic in `startGame()`. To open the secret door, the player has to type `unlock`, then use crafting (`c`) and type a number to choose the item to craft, mining (`m`) and movement (`WSAD`) at least once each, in any order, and then type `open`. To simplify the DFA, we chose to represent the crafting command as a single step, instead of checking for a number entered after typing `c`.

`WSAD` stands for any movement command (`w`, `a`, `s`, `d`). The other commands never change any of the flags, so they are self-loops on every state and we left them out of the table.

## States
- q0: start state, door locked. Commands typed before `unlock` don't count, so everything except `unlock` loops here.
- q1: `unlock` was typed, no other command yet.
- q2: crafting done.
- q3: mining done.
- q4: movement done.
- q5: crafting and mining done.
- q6: crafting and movement done.
- q7: mining and movement done.
- q8: all three done, the door is ready to open.
- q9: accepting state, the door is open. It loops on every input because the player is already in the secret area.

## Transitions
- `c`, `m` and `WSAD` move to the state that adds that command. Repeating a command that was already done keeps the DFA in the same state.
- A command counts even if the action fails. For example `c` without enough resources still sets `craftingCommandEntered`.
- `unlock` loops on q1 to q8, because in the code it only sets `unlockMode = true` again and doesn't reset the flags.
- `open` in q0 to q7 goes back to q0. The game prints "Invalid passkey" and resets `unlockMode` and all the flags, so the player has to start again with `unlock`.
- `open` in q8 goes to q9 and the door opens.

# Examples
## Valid examples
- unlock, c, m, w, open
- s, d, d, unlock, m, c, a, open
- unlock, m, c, a, a, d, m, w, m, open
- unlock, d, a, m, c, open, d, d, w, a, s, d

## Invalid examples
- unlock, open
- unlock, m, m, open
- unlock, m, c, a
- a, m, c, open