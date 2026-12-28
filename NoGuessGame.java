import java.util.Random;
import java.util.Scanner;

public class NoGuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int bAttempt = 0;
        boolean repeatGame = true;

        System.out.println("Number Guessing Game");

        while (repeatGame) {
            // picking difficulty
            int ulimit = 100;
            System.out.println("\nChoose level: 1 for Easy (1-50), 2 for Medium (1-100), 3 for Hard (1-500)");
            System.out.print("Enter choice: ");
            String lvlInput = sc.nextLine();

            if (lvlInput.equals("1")) {
                ulimit = 50;
            } else if (lvlInput.equals("3")) {
                ulimit = 500;
            } else {
                // defaults to medium if 2 or anything else is entered
                ulimit = 100;
            }

            int scrNo = r.nextInt(ulimit) + 1;
            int aCount = 0;
            int usrGuess = 0;

            System.out.println("I have chosen a number between 1 and " + ulimit + ".");

            while (usrGuess != scrNo) {
                System.out.print("Your guess: ");
                String input = sc.nextLine();

                try {
                    usrGuess = Integer.parseInt(input);
                } catch (Exception e) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                if (usrGuess < 1 || usrGuess > ulimit) {
                    System.out.println("Number should be between 1 and " + ulimit + ".");
                    continue;
                }

                aCount++;

                if (usrGuess < scrNo) {
                    System.out.println("Too low, try again.");
                } else if (usrGuess > scrNo) {
                    System.out.println("Too high, try again.");
                } else {
                    System.out.println("Correct! You guessed it in " + aCount + " attempts.");

                    if (bAttempt == 0 || aCount < bAttempt) {
                        bAttempt = aCount;
                        System.out.println("New best score: " + bAttempt + " attempts");
                    } else {
                        System.out.println("Best score: " + bAttempt + " attempts");
                    }
                }
            }

            System.out.print("\nDo you want to play again? (y/n): ");
            String ans = sc.nextLine();
            if (!ans.equalsIgnoreCase("y")) {
                repeatGame = false;
            }
        }

        System.out.println("Thanks for playing!");
        sc.close();
    }
}