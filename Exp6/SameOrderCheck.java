package Exp6;
import java.util.Scanner;

public class SameOrderCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Text: ");
        String text = sc.nextLine();

        System.out.print("Enter Pattern: ");
        String pattern = sc.nextLine();

        int i = 0, j = 0;

        while (i < text.length() && j < pattern.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            i++;
        }

        if (j == pattern.length())
            System.out.println("Pattern characters are in same order.");
        else
            System.out.println("Pattern characters are NOT in same order.");
    }
}