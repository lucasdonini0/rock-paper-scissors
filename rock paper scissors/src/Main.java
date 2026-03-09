import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // variables
        String[] choices = {"rock", "paper", "scissors"};
        String userChoice;
        String computerChoice;
        String playAgain = "yes";
        int wins = 0;
        int losses = 0;

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("****************************");
        System.out.println("Rock, paper, scissors game!");
        System.out.println("****************************");
        do {
            System.out.println("Enter your move (rock, paper, scissors): ");
            userChoice = scanner.nextLine().toLowerCase();
            if (!userChoice.equals("rock") && !userChoice.equals("paper") && !userChoice.equals("scissors")){
                System.out.println("Invalid Choice!");
                continue;
            }

            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer Choice: " + computerChoice);

            if (userChoice.equals(computerChoice)){
                System.out.println("Tie!");
            }
            else if ((userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                    (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                    (userChoice.equals("scissors") && computerChoice.equals("paper"))){
                System.out.println("You win!");
                wins++;
            }
            else {
                System.out.println("You lose!");
                losses++;
            }
            System.out.print("Want to continue playing? (yes/no) ");
            playAgain = scanner.nextLine().toLowerCase();

        }while (playAgain.equals("yes"));
        System.out.println("The game is over!");
        System.out.println("Wins: " + wins + "\nLosses: " + losses);
    }
}
