package Exp6;
import java.util.Scanner;

class Node {
    String word;
    int count;
    Node left, right;

    Node(String word) {
        this.word = word;
        count = 1;
    }
}

public class WordCountBST {
    static Node root = null;

    static Node insert(Node root, String word) {
        if (root == null)
            return new Node(word);

        if (word.compareTo(root.word) < 0)
            root.left = insert(root.left, word);
        else if (word.compareTo(root.word) > 0)
            root.right = insert(root.right, word);
        else
            root.count++;

        return root;
    }

    static void display(Node root) {
        if (root != null) {
            display(root.left);
            System.out.println(root.word + " = " + root.count);
            display(root.right);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sentence:");
        String text = sc.nextLine();

        String words[] = text.split(" ");

        for (String w : words) {
            root = insert(root, w);
        }

        System.out.println("Word Count:");
        display(root);
    }
}