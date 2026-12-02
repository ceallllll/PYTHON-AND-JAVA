import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] numbers = new int[2][6];

        System.out.println("Enter 12 numbers:");
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 6; col++) {
                numbers[row][col] = sc.nextInt();
            }
        }

        System.out.print("Enter a number to search: ");
        int search = sc.nextInt();

        int count = 0;
        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 6; col++) {
                if (numbers[row][col] == search) {
                    count++;
                }
            }
        }

        System.out.println("Occurrence/s: " + count);

        sc.close();
    }
}
