import java.util.Scanner;

public class LoopsLoopsLoops {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // while loop
        int i = 1;
        System.out.println("Below is generated using while loop:");
        while (i <= 20) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println("\n");

        // dowhile loop
        int j = 50;
        System.out.println("Below is generated using dowhile loop:");
        do {
            System.out.print(j + " ");
            j--;
        } while (j >= 35);
        System.out.println("\n");

        // loop
        System.out.println("Below is generated using for loop:");
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}
