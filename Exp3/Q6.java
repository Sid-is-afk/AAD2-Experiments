import java.util.LinkedHashSet;
import java.util.Scanner;

public class Q6{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a string to remove duplicates: ");
        String input = scanner.nextLine();
        
        
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        
        
        for (char c : input.toCharArray()) {
            set.add(c);
        }
        
        
        StringBuilder result = new StringBuilder();
        for (char c : set) {
            result.append(c);
        }
        
        System.out.println("\n--- Results ---");
        System.out.println("Original String: " + input);
        System.out.println("Final HashSet Content: " + set);
        System.out.println("String Without Duplicates: " + result.toString());
        
        scanner.close();
    }
}