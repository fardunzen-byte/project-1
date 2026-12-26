import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int max, min, item, found = -1;

        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        max = a[0];
        min = a[0];
        System.out.print("Enter item to search: ");
        item = sc.nextInt();
        for (int i = 0; i < 5; i++) {

            if (a[i] == item) {
                found = i;
            }

            if (a[i] > max) {
                max = a[i];
            }

            if (a[i] < min) {
                min = a[i];
            }
        }
        if (found != -1) {
            System.out.println("Item found at position: " + (found + 1));
        } else {
            System.out.println("Item not found");
        }
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);

        sc.close();
    }
}