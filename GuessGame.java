import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secret = 42;
        int guess = 0;
        int attempts = 0;

        while (guess != secret) {

            System.out.print("Enter your guess: ");

            guess = input.nextInt();

            attempts++;

            if (guess > secret) {
                System.out.println("Too high");

            } else if (guess < secret) {
                System.out.println("Too low");

            }

            else {
                System.out.println("Correct");
            }
        }

        System.out.println("You guessed it in " + attempts + " attempts.");

        input.close();
    }
}