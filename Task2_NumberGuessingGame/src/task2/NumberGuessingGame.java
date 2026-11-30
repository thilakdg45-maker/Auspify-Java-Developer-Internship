package task2;

import java.util.Random;
import java.util.Scanner;

/**
 * Task 2: Number Guessing Game
 * An interactive console game where the player guesses a randomly generated
 * number
 * with hints, attempt tracking, and replay capability.
 **/
public class NumberGuessingGame {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        NumberGuessingGame game = new NumberGuessingGame();
        game.start();
    }

    public void start() {
        System.out.println("=================================================");
        System.out.println("        WELCOME TO NUMBER GUESSING GAME        ");
        System.out.println("=================================================");
        System.out.println("Try to guess the secret number in the fewest attempts!");

        int totalRounds = 0;
        int totalWon = 0;
        int bestScore = Integer.MAX_VALUE;

        boolean playAgain = true;
        while (playAgain) {
            totalRounds++;
            System.out.println("\n-------------------------------------------------");
            System.out.println("                ROUND " + totalRounds);
            System.out.println("-------------------------------------------------");

            int maxRange = selectDifficulty();
            int maxAttempts = calculateMaxAttempts(maxRange);

            // Step 1: Generate a random number between 1 and maxRange
            int targetNumber = random.nextInt(maxRange) + 1;
            int attemptsUsed = 0;
            boolean hasWon = false;

            System.out.println("\nI have picked a secret number between 1 and " + maxRange + ".");
            System.out.println("You have " + maxAttempts + " attempts. Good luck!\n");

            while (attemptsUsed < maxAttempts) {
                // Step 4: Count number of attempts
                attemptsUsed++;
                int remaining = maxAttempts - attemptsUsed;

                // Step 2: Take user input for guessing
                int guess = readValidInt("Attempt #" + attemptsUsed + " -> Enter your guess: ", 1, maxRange);

                // Step 3: Provide hints (higher/lower)
                if (guess == targetNumber) {
                    // Step 5: Display result
                    System.out.println(
                            "\nBINGO! Congratulations! You guessed the number " + targetNumber + " correctly!");
                    System.out.println("Total attempts taken: " + attemptsUsed + " / " + maxAttempts);
                    hasWon = true;
                    totalWon++;
                    if (attemptsUsed < bestScore) {
                        bestScore = attemptsUsed;
                        System.out.println(" NEW BEST SCORE: " + bestScore + " attempt(s)!");
                    }
                    break;
                } else if (guess < targetNumber) {
                    System.out.print(" Too LOW! Think HIGHER.");
                } else {
                    System.out.print(" Too HIGH! Think LOWER.");
                }

                if (remaining > 0) {
                    System.out.println(" (" + remaining + " attempt(s) remaining)");
                } else {
                    System.out.println();
                }
            }

            if (!hasWon) {
                System.out.println("\n Game Over! You've used all " + maxAttempts + " attempts.");
                System.out.println("The secret number was: " + targetNumber);
            }

            // Ask to play again
            playAgain = askYesNo("\nWould you like to play another round? (y/n): ");
        }

        // Summary
        System.out.println("\n=================================================");
        System.out.println("                 GAME SUMMARY                    ");
        System.out.println("=================================================");
        System.out.println("Total Rounds Played : " + totalRounds);
        System.out.println("Rounds Won          : " + totalWon);
        System.out.println("Rounds Lost         : " + (totalRounds - totalWon));
        if (bestScore != Integer.MAX_VALUE) {
            System.out.println("Best Score (Lowest Attempts) : " + bestScore);
        }
        System.out.println("Thank you for playing! Have a great day! ");
        System.out.println("=================================================");
    }

    private int selectDifficulty() {
        System.out.println("Select Difficulty Level:");
        System.out.println(" 1. Easy   (Range: 1 to 50,  Attempts: 10)");
        System.out.println(" 2. Medium (Range: 1 to 100, Attempts: 7)");
        System.out.println(" 3. Hard   (Range: 1 to 200, Attempts: 7)");
        int choice = readValidInt("Choose difficulty (1-3): ", 1, 3);
        return switch (choice) {
            case 1 -> 50;
            case 2 -> 100;
            case 3 -> 200;
            default -> 100;
        };
    }

    private int calculateMaxAttempts(int range) {
        return switch (range) {
            case 50 -> 10;
            case 100 -> 7;
            case 200 -> 7;
            default -> 7;
        };
    }

    private int readValidInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(line);
                if (val < min || val > max) {
                    System.out.println(" Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a numeric integer.");
            }
        }
    }

    private boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes"))
                return true;
            if (input.equals("n") || input.equals("no"))
                return false;
            System.out.println("Invalid choice. Please enter 'y' for yes or 'n' for no.");
        }
    }
}
