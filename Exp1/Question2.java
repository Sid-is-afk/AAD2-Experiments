package Exp1;
import java.util.*;
class Node {
    int data;
    Node left, right;
    public Node(int item) {
        data = item; left = right = null;
    }
}

public class Question2 {
    public static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left = insert(root.left, data);
        else if (data > root.data) root.right = insert(root.right, data);
        return root;
    }

    public static void preOrder(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preOrder(node.left);
        preOrder(node.right);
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
        
        System.out.print("Pre-Order Traversal Output: ");
        preOrder(root);
        System.out.println();
    }
}