# Transition table

|        | open | unlock | c   | m   | WSAD |
| ------ | ---- | ------ | --- | --- | ---- |
| **q0** | q0   | q1     | q0  | q0  | q0   |
| **q1** | q0   | q1     | q2  | q3  | q4   |
| **q2** | q0   | q2     | q2  | q5  | q6   |
| **q3** | q0   | q3     | q5  | q3  | q7   |
| **q4** | q0   | q4     | q6  | q7  | q4   |
| **q5** | q0   | q5     | q5  | q5  | q8   |
| **q6** | q0   | q6     | q6  | q6  | q6   |
| **q7** | q0   | q7     | q8  | q8  | q7   |
| **q8** | q9   | q8     | q8  | q8  | q8   |
| **q9** | q9   | q9     | q9  | q9  | q9   |