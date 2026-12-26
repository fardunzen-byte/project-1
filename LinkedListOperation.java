import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListOperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();

        // Insertion
        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) {
            list.add(sc.nextInt());
        }
        System.out.println("Linked List: " + list);

        // Deletion
        System.out.print("Enter value to delete: ");
        int value = sc.nextInt();
        
        list.remove(Integer.valueOf(value));
        System.out.println("After Deletion: " + list);
        sc.close();
    }
}