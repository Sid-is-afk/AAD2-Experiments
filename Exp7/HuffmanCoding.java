package Exp7;
import java.util.*;

class HuffmanNode {
    int frequency;
    char character;
    HuffmanNode left;
    HuffmanNode right;
}
class MyComparator implements Comparator<HuffmanNode> {
    public int compare(HuffmanNode x, HuffmanNode y) {
        return x.frequency - y.frequency;
    }
}
public class HuffmanCoding {
    public static void printCode(HuffmanNode root, String s) {
        if (root.left == null && root.right == null) {
            System.out.println(root.character + " : " + s);
            return;
        }
        printCode(root.left, s + "0");
        printCode(root.right, s + "1");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of characters: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid input. You need at least 1 character.");
            sc.close();
            return;
        }
        char[] charArray = new char[n];
        int[] charFreq = new int[n];
        System.out.println("Enter characters:");
        for (int i = 0; i < n; i++) {
            charArray[i] = sc.next().charAt(0);
        }
        System.out.println("Enter frequencies:");
        for (int i = 0; i < n; i++) {
            charFreq[i] = sc.nextInt();
            if (charFreq[i] < 0) {
                System.out.println("Frequencies cannot be negative. Please restart.");
                sc.close();
                return;
            }
        }
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(new MyComparator());
        for (int i = 0; i < n; i++) {
            HuffmanNode node = new HuffmanNode();
            node.character = charArray[i];
            node.frequency = charFreq[i];
            node.left = null;
            node.right = null;
            pq.add(node);
        }
        System.out.println("\nHuffman Codes:");
        if (pq.size() == 1) {
            HuffmanNode singleNode = pq.poll();
            System.out.println(singleNode.character + " : 0");
            sc.close();
            return;
        }
        HuffmanNode root = null;
        while (pq.size() > 1) {
            HuffmanNode x = pq.poll();
            HuffmanNode y = pq.poll();
            HuffmanNode f = new HuffmanNode();
            f.frequency = x.frequency + y.frequency;
            f.character = '-';
            f.left = x;
            f.right = y;
            root = f;
            pq.add(f);
        }
        printCode(root, "");
        sc.close();
    }
}