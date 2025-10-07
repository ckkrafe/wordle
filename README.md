# Wordle Game (Java)

This is a simple terminal-based Wordle game written in Java.

## How to Play
- Guess the 5-letter word in up to 6 attempts.
- After each guess, you'll receive feedback:
  - [A]: Correct letter in the correct position
  - (A): Correct letter in the wrong position
  - a: Letter not in the word

## How to Run
1. Make sure you have Java installed.
2. Open a terminal in this directory.
3. Compile the game:
   ```powershell
   javac src/Wordle.java
   ```
4. Run the game:
   ```powershell
   java -cp src wordlegame.Wordle
   ```

## Customization
- You can add more words to the `WORD_LIST` in `Wordle.java`.

Enjoy playing!
