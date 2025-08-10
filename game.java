package codesoft;
	import java.util.Scanner;
	import java.util.Random;

	public class NumberGuessingGame {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Random rand = new Random();
	        int maxAttempts = 5;
	        int score = 0;
	        String playAgain;

	        do {
	            int numberToGuess = rand.nextInt(100) + 1;
	            int attempts = 0;
	            boolean guessedCorrectly = false;

	            System.out.println("Guess a number between 1 and 100. You have " + maxAttempts + " attempts.");

	            while (attempts < maxAttempts) {
	                System.out.print("Enter your guess: ");
	                int guess = sc.nextInt();
	                attempts++;

	                if (guess == numberToGuess) {
	                    System.out.println("Correct! You guessed it in " + attempts + " attempts.");
	                    guessedCorrectly = true;
	                    score++;
	                    break;
	                } else if (guess < numberToGuess) {
	                    System.out.println("Too low.");
	                } else {
	                    System.out.println("Too high.");
	                }
	            }

	            if (!guessedCorrectly) {
	                System.out.println("You've used all attempts. The number was: " + numberToGuess);
	            }

	            System.out.print("Do you want to play again? (yes/no): ");
	            playAgain = sc.next();
	        } while (playAgain.equalsIgnoreCase("yes"));

	        System.out.println("Thanks for playing! Your score: " + score);
	        sc.close();
	    }
	}


