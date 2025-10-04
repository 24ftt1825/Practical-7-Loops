import java.util.Scanner;

public class RockPaperScissorLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int rounds = 0;
        int userScore = 0;
        int compScore = 0;
        int userChoice, compChoice;
        String cont;

        do {
            System.out.print("Enter rock (0), paper (1), scissor (2): ");
            userChoice = input.nextInt();
            compChoice = (int)(Math.random() * 3);

            System.out.print("The computer is ");
            switch (compChoice) {
                case 0: System.out.print("rock. ");
                 break;
                case 1: System.out.print("paper. "); 
                break;
                case 2: System.out.print("scissor. "); 
                break;
            }

            System.out.print("You are ");
            switch (userChoice) {
                case 0: System.out.print("rock. "); 
                break;
                case 1: System.out.print("paper. ");
                 break;
                case 2: System.out.print("scissor. ");
                 break;
            }

            if (userChoice == compChoice) {
                System.out.println("It is a draw.");
            } else if ((userChoice == 0 && compChoice == 2) ||
                       (userChoice == 1 && compChoice == 0) ||
                       (userChoice == 2 && compChoice == 1)) {
                System.out.println("You win.");
                userScore++;
            } else {
                System.out.println("You lose.");
                compScore++;
            }

            rounds++;
            System.out.print("\nEnter y to play again: ");
            cont = input.next();
            System.out.println();

        } while (cont.equalsIgnoreCase("y"));

        System.out.println("In the total of " + rounds + " round(s), You scored " 
                           + userScore + ", Computer scored " + compScore);
        if (userScore > compScore) {
            System.out.println("You won the game.");
        } else if (userScore < compScore) {
            System.out.println("You lose the game.");
        } else {
            System.out.println("It is a draw game.");
        }
    }
}
