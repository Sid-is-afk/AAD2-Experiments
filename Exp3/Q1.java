/*Write a program to store this list of 10 numbers [23, 4, 57, 82, 95, 13, 113, 224, 72, 18] 
in a hash table of size 10. Design a division-based hash function (modulo method) to 
store the elements and find the number of collisions that occurred.  */
import java.util.Arrays;

public class Q1 {
    public static void main(String[] args) {
        int[] numbers = {23, 4, 57, 82, 95, 13, 113, 224, 72, 18};
        Integer[] hashTable = new Integer[10];
        int collisions = 0;

        for (int num : numbers) {
            int index = num % 10;
            
            if (hashTable[index] == null) {
                hashTable[index] = num;
            } else {
                
                collisions++;
            }
        }
        
        System.out.println("Total number of collisions occurred: " + collisions);
        System.out.println("Final Hash Table (No Resolution): " + Arrays.toString(hashTable));
    }
}