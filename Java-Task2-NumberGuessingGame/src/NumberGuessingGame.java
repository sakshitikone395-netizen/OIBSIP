
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int round = 1;
        int totalScore = 0;
        String playAgain = "yes";

        while (playAgain.equalsIgnoreCase("yes")) {

            int number = random.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\n===== NUMBER GUESSING GAME =====");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have only 7 attempts!");

            while (attempts < 7) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You won!");
                    guessed = true;
                    totalScore++;
                    break;
                } else if (guess > number) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

                System.out.println("Attempts remaining: " + (7 - attempts));
            }

            if (!guessed) {
                System.out.println("You Lost!");
                System.out.println("Correct number was: " + number);
            }

            System.out.println("Round: " + round);
            System.out.println("Attempts used: " + attempts);
            System.out.println("Your score: " + totalScore);

            round++;

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();
        }

        System.out.println("Thank you for playing!");
        sc.close();
    }
}
