import java.util.Scanner;

public class newproject {
    public static void main(String[] args) {
        // Create a program where the computer generates a random
        // number and the user tries to guess it, receiving
        // feedback on whether the guess is "too high" or
        // "too low". This project teaches random number
        // generation, user input (using the Scanner class),
        // loops, and conditional statements.
        System.out.println("You get 5 guesses to guess the number!");
        var randomNumber = Math.round(Math.random() * 100);

        var scanner = new Scanner(System.in);
        int inputNum = scanner.nextInt();
        boolean pass = false;

        for (int i = 0; i < 5; i++) {
            if (inputNum < randomNumber) {
                System.out.println("Guess a higher number: ");
            } else if (inputNum > randomNumber) {
                System.out.println("Guess a lower number: ");
            } else {

                pass = true;
                break;
            }

            scanner = new Scanner(System.in);
            inputNum = scanner.nextInt();
        }
        if (inputNum == randomNumber) {
            System.out.println("You are correct!");
        } else {
            System.out.println("You failed");
        }
        scanner.close();
    }
}
