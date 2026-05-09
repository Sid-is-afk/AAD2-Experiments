package Exp1;
import java.util.*;
class Node {
    int data;
    Node left, right;
    public Node(int item) {
        data = item; left = right = null;
    }
}

public class Question3 {
    public static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left = insert(root.left, data);
        else if (data > root.data) root.right = insert(root.right, data);
        return root;
    }

    public static void postOrder(Node node) {
        if (node == null) return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data + " ");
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
        
        System.out.print("Post-Order Traversal Output: ");
        postOrder(root);
        System.out.println();
    }
}