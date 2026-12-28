# AscentLabs_Java_Task1

A console-based Number Guessing Game written in Java for Task 1 of my Ascent Labs Java Internship.

## What it does
- Lets the player choose between three difficulty levels: Easy (1–50), Medium (1–100), and Hard (1–500).
- Generates a random target number and gives "too high" or "too low" hints after every guess.
- Counts total attempts per round and tracks the best (lowest) attempt score across multiple rounds.
- Validates user input using `try-catch` so invalid text or out-of-range numbers show a friendly warning instead of crashing.

## How to run
1. Clone this repository:
bash
git clone [https://github.com/SUMITGUPTA50/AscentLabs_Java_Task1.git](https://github.com/SUMITGUPTA50/AscentLabs_Java_Task1.git)
cd AscentLabs_Java_Task1

##output
--- Welcom to Number Gussing Game ---
Select difficulty:
1. Easy (1 to 50)
2. Medium (1 to 100)
3. Hard (1 to 500)
Enter choise: 1
I have picked a number between 1 and 50. Try to guess it!
Enter your guess: 25
Too low! Try a bigger number.
Enter your guess: 38
Too high! Try a smaller number.
Enter your guess: 31
Correct! You guessed it in 3 attempts.
Best Score so far: 3 attempts
Play again? (y/n): n
Thanks for playing!
