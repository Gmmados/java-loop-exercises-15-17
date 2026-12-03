import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark " + i + ": ");
            int mark = input.nextInt();
            total += mark;
        }

        double average = total / 5.0;

        System.out.println("Total = " + total);
        System.out.println("Average = " + average);

        input.close();
    }
}
