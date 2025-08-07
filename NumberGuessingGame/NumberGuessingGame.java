import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    private int targetNumber;
    private int attemptCount;
    private Scanner scanner;

    public NumberGuessingGame() {
        Random random = new Random();
        targetNumber = random.nextInt(100) + 1; 
        attemptCount = 0;
        scanner = new Scanner(System.in);
    }

    public boolean playGame() { 
        System.out.print("Make a guess between 1 and 100 or type '0' to quit: ");

        int guess = 0;
        try {
            guess = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input, please enter a number.");
            return true;  
        }

        if (guess == 0) {
            System.out.println("You quit the game, see you next time!");
            return false;
        }

        if (guess < 1 || guess > 100) {
            System.out.println("Please enter a number between 1 and 100.");
            return true;  
        }

        attemptCount++;

        if (guess > targetNumber) {
            System.out.println("Too high, try a lower number.");
        } else if (guess < targetNumber) {
            System.out.println("Too low, try a higher number.");
        } else {
            System.out.println("Congratulations! You guessed the number in " + attemptCount + " attempts.");
            return false;  
        }

        return true;  
    }

    public void closeScanner() {
        scanner.close();
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Number Guessing Game!");

        NumberGuessingGame game = new NumberGuessingGame();
        boolean gameContinues = true;

        while (gameContinues) {
            gameContinues = game.playGame();
        }

        game.closeScanner();

        System.out.println("Thanks for playing the game, take care!");
    }
}
