import java.util.HashMap;
import java.util.Scanner;

public class Q8{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the first string: ");
        
        String str1 = scanner.nextLine().replaceAll("\\s", "").toLowerCase(); 
        
        System.out.print("Enter the second string: ");
        String str2 = scanner.nextLine().replaceAll("\\s", "").toLowerCase();
        
        System.out.println("\n--- Processing ---");
        boolean isAnagram = checkAnagram(str1, str2);
        
        System.out.println("\n--- Results ---");
        System.out.println("Are the given strings anagrams? " + isAnagram);
        
        scanner.close();
    }

    public static boolean checkAnagram(String s1, String s2) {
        
        if (s1.length() != s2.length()) {
            return false;
        }

        HashMap<Character, Integer> charCountMap = new HashMap<>();

        
        for (char c : s1.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }
        System.out.println("HashMap after hashing String 1: " + charCountMap);

        
        for (char c : s2.toCharArray()) {
            
            if (!charCountMap.containsKey(c)) {
                return false;
            }
            
            charCountMap.put(c, charCountMap.get(c) - 1);
            
            
            if (charCountMap.get(c) == 0) {
                charCountMap.remove(c);
            }
        }
        
        System.out.println("Final HashMap state after checking String 2: " + charCountMap);
        
        
        return charCountMap.isEmpty();
    }
}