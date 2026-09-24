//[Fully AI generated with GTP6- Astra light]
This file describes what we did in our fourth week (24 September 2026).

We worked on the Java chat client and continued our work on the DFA for JavaCraft’s hidden door.

1. Working with the chat client

We downloaded the latest code from Canvas and worked with Chat.java. We explored how the client connects to the server, sends messages and receives responses. An empty line is used to ping the server, and the server responds with "+".

2. Sending messages

We added `output.flush()` after sending a message to make sure the buffered output is sent to the server. We also experimented with changing the program’s behaviour when reading from the server returns `null`.

3. Checking message format

We added `isRightFormat()` to check messages against the intended format `@username: message`. Messages that fail the check are not sent, and the program displays an explanation of the expected format.

We also added `getUserMessage()` to extract the message after the server’s `>>>` prefix and applied the format check before displaying received messages.

4. Testing the chat

We exchanged messages and saved a chat.log file. We tested incorrectly formatted messages, such as a message without "@" and one without a colon. The log shows the error messages followed by correctly formatted messages.

5. Updating the DFA

We updated the DFA diagram for the hidden door, including changes to the loop at q0. We added a transition table and examples of valid and invalid command sequences.

6. Organising deliverables

We organised the chat code, chat log, DFA diagram, transition table, flowcharts and function analyses in the Source Code (deliverable) folder.