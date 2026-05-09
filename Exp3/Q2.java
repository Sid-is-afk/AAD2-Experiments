/*Write a program to store this list of 10 numbers [23, 4, 57, 82, 95, 13, 113, 224, 72, 18] 
in a hash table of size 10.Design a method to use Linear Probing to resolve collisions while storing the list of 
numbers in the hash table. */

import java.util.*;
public class Q2 {
    public static void main(String[] args) {
        int[] numbers = {23, 4, 57, 82, 95, 13, 113, 224, 72, 18};
        int hashTableSize = 10;
        int[] hashTable = new int[hashTableSize];
        Arrays.fill(hashTable, -1); 
        int collisions = 0;

        for (int number : numbers) {
            int hashIndex = number % hashTableSize; 
            while (hashTable[hashIndex] != -1) {
                collisions++; 
                hashIndex = (hashIndex + 1) % hashTableSize; 
            }
            hashTable[hashIndex] = number; 
        }

        System.out.println("Hash Table: " + Arrays.toString(hashTable));
        System.out.println("Number of Collisions: " + collisions);
    }
}
