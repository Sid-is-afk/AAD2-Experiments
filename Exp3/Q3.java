/*Write a program to store this list of 10 numbers [23, 4, 57, 82, 95, 13, 113, 224, 72, 18] 
in a hash table of size 10.Design a method to use Quadratic Probing to resolve collisions while storing the list of 
numbers in the hash table. */

import java.util.Arrays;

public class Q3{
    public static void main(String[] args) {
        int[] numbers = {23, 4, 57, 82, 95, 13, 113, 224, 72, 18};
        Integer[] hashTable = new Integer[10];

        for (int num : numbers) {
            int index = num % 10;
            int i = 0;
            
            // Search for an empty slot quadratically
            while (hashTable[(index + i * i) % 10] != null && i < 10) {
                i++;
            }
            
            if (i < 10) {
                hashTable[(index + i * i) % 10] = num;
            } else {
                System.out.println("Probing limit reached, could not insert: " + num);
            }
        }
        
        System.out.println("Final Hash Table (Quadratic Probing): " + Arrays.toString(hashTable));
    }
}
