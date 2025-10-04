import java.util.Scanner;

public class CountingNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number, total = 0, count = 0, pos = 0, neg = 0;
        double average;

        System.out.println("Enter an integer, the input ends if it is 0:");
        while (true) {
            number = input.nextInt();
            if (number == 0) break;

            if (number > 0) pos++;
            else neg++;

            total += number;
            count++;
        }

        if (count == 0) {
            System.out.println("No number is entered except for 0 to end the program.");
        } else {
            average = (double) total / count;
            System.out.println("The number of positive is " + pos);
            System.out.println("The number of negatives is " + neg);
            System.out.println("The total is " + total);
            System.out.printf("The average is %.2f\n", average);
        }
    }
}
