import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.print("enter five numbers: ");
        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }

        int highest = numbers[0];
        for (int i = 1; i < 5; i++) {
            if (numbers[i] > highest) {
                highest = numbers[i];
            }
        }

        System.out.println("\nthe highest is: " + highest);
        System.out.println("\nthe difference from the highest are:\n");

        for (int i = 0; i < 5; i++) {
            int diff = highest - numbers[i];
            System.out.println(highest + " - " + numbers[i] + " = " + diff);
        }

        sc.close();
    }
}
