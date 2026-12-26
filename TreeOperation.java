import java.util.Scanner;

public class TreeOperation {
    static class Node {
        int data;
        Node left, right;
        Node(int d) {
            data = d;
        }
    }
    static Node insert(Node root, int d) {
        if (root == null)
            return new Node(d);
        if (d < root.data)
            root.left = insert(root.left, d);
        else
            root.right = insert(root.right, d);
        return root;
    }
    static Node delete(Node root, int d) {
        if (root == null)
            return null;
        if (d < root.data)
            root.left = delete(root.left, d);
        else if (d > root.data)
            root.right = delete(root.right, d);
        else {
            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;
            Node temp = root.right;
            while (temp.left != null)
                temp = temp.left;

            root.data = temp.data;
            root.right = delete(root.right, temp.data);
        }

        return root;
    }

    static void display(Node root) {
        if (root != null) {
            display(root.left);
            System.out.print(root.data + " ");
            display(root.right);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = null;
        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) {
            root = insert(root, sc.nextInt());
        }
        System.out.print("Tree elements: ");
        display(root);
        System.out.print("\nEnter value to delete: ");
        int x = sc.nextInt();
        root = delete(root, x);
        System.out.print("After deletion: ");
        display(root);
        sc.close();
    }
}