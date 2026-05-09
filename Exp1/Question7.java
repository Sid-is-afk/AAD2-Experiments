package Exp1;
import java.util.*;
class Node {
    int data;
    Node left, right;
    public Node(int item) {
        data = item; left = right = null;
    }
}

public class Question7 {
    public static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left = insert(root.left, data);
        else if (data > root.data) root.right = insert(root.right, data);
        return root;
    }

    public static void nthInOrder(Node node, int n, int[] count) {
        if (node == null) return;
        
        nthInOrder(node.left, n, count);
        
        count[0]++;
        if (count[0] == n) {
            System.out.println("The " + n + "th In-Order value is: " + node.data);
            return;
        }
        
        nthInOrder(node.right, n, count);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Node root = null;
        
        System.out.print("Enter the number of nodes: ");
        int numNodes = scanner.nextInt();
        
        System.out.println("Enter the " + numNodes + " values:");
        for (int i = 0; i < numNodes; i++) {
            root = insert(root, scanner.nextInt());
        }
        
        System.out.print("Enter the value of N to find the Nth In-Order node: ");
        int n = scanner.nextInt();
        
        int[] count = {0};
        nthInOrder(root, n, count);
    }
}