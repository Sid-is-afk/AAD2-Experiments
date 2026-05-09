package Exp6;
import java.util.Scanner;

public class TrueRabinKarp {
    public final static int d = 256; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Text: ");
        String text = sc.nextLine();

        System.out.print("Enter Pattern: ");
        String pattern = sc.nextLine();
        int q = 101; 
        
        search(pattern, text, q);
        sc.close();
    }

    static void search(String pattern, String text, int q) {
        int m = pattern.length();
        int n = text.length();
        int i, j;
        int p = 0; 
        int t = 0; 
        int h = 1;
        boolean found = false;

        for (i = 0; i < m - 1; i++)
            h = (h * d) % q;

        for (i = 0; i < m; i++) {
            p = (d * p + pattern.charAt(i)) % q;
            t = (d * t + text.charAt(i)) % q;
        }

        for (i = 0; i <= n - m; i++) {
            if (p == t) {
                for (j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j))
                        break;
                }

                if (j == m) {
                    System.out.println("Pattern found at position: " + i);
                    found = true;
                }
            }

            if (i < n - m) {
                t = (d * (t - text.charAt(i) * h) + text.charAt(i + m)) % q;
                
                if (t < 0)
                    t = (t + q);
            }
        }
        
        if (!found) {
            System.out.println("Pattern not found.");
        }
    }
}