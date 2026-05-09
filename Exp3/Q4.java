import java.util.LinkedList;

public class Q4{
    public static void main(String[] args) {
        int[] numbers = {23, 4, 57, 82, 95, 13, 113, 224, 72, 18};
        
        
        @SuppressWarnings("unchecked")
        LinkedList<Integer>[] hashTable = new LinkedList[10];
        
        
        for (int i = 0; i < 10; i++) {
            hashTable[i] = new LinkedList<>();
        }

        for (int num : numbers) {
            int index = num % 10;
            hashTable[index].add(num);
        }
        
        
        System.out.println("Final Hash Table (Separate Chaining):");
        for (int i = 0; i < 10; i++) {
            System.out.println("Index " + i + ": " + hashTable[i]);
        }
    }
}