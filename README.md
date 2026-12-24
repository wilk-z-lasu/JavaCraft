# JavaCraft

A console block-world game in Java with an RSA-encrypted multiplayer chat.

This was a group project by three first-year Computer Science students at Maastricht University (September – October 2026). The base game and the outline of the chat client were provided by the course. We documented, extended and secured them.

## What we added

- **Encrypted chat:** messages are encrypted with RSA before they are sent and decrypted when they arrive
- **Message validation:** chat messages must follow the format `@name: text`, checked with logic designed as a finite automaton
- **Chat inside the game:** players can open the chat with the `Chat` action
- **New content:** extra block types and a crafting recipe
- **Documentation:** flowcharts, function analysis and automata diagrams

## How the encryption works

1. The text is converted to a number (base 256).
2. It is encrypted as `c = m^e mod N`, where `N` is the product of two 512-bit primes and `e = 65537`.
3. It is decrypted as `m = c^d mod N`, where `d` is the modular inverse of `e` modulo `φ(N)`.

The code is in [`Chat.java`](Chat.java) and uses Java's `BigInteger`.

**The private key is public on purpose.** This is a learning project, so the demo key pair, including the private key, is written directly in `Chat.java`. That way anyone can run the code and follow the maths. In real software the private key would be kept secret, and RSA would be used with padding.

## Run it

```sh
javac JavaCraft.java Chat.java
java JavaCraft
```

The chat connects to a server run by the course, so it may no longer be available. The rest of the game works without it.

## Note

Lab credentials and server logs are not included in this repository.
