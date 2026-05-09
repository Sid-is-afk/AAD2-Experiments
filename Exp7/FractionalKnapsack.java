package Exp7;
import java.util.*;

class Item {
    int weight, value;
    double ratio;
    Item(int weight, int value) {
        this.weight = weight;
        this.value = value;
        this.ratio = (double) value / weight;
    }
}
public class FractionalKnapsack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("No items to process.");
            sc.close();
            return;
        }
        System.out.print("Enter knapsack capacity: ");
        int W = sc.nextInt();
        if (W < 0) {
            System.out.println("Capacity cannot be negative.");
            sc.close();
            return;
        }
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter weight and value of item " + (i + 1) + ":");
            int weight = sc.nextInt();
            int value = sc.nextInt();
            if (weight <= 0) {
                System.out.println("Invalid weight! Weight must be greater than 0. Please try again.");
                i--; 
                continue;
            }
            items[i] = new Item(weight, value);
        }
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));
        double totalValue = 0;
        int currentWeight = 0;
        System.out.println("\nSelected Items:");
        for (Item item : items) {
            if (currentWeight + item.weight <= W) {
                currentWeight += item.weight;
                totalValue += item.value;
                System.out.println("Take full item of weight " + item.weight);
            }
            else {
                int remaining = W - currentWeight;
                if (remaining > 0) {
                    totalValue += item.ratio * remaining;
                    System.out.println("Take " + remaining + " weight from item of weight " + item.weight);
                }
                break;
            }
        }
        System.out.println("\nMaximum Total Value = " + totalValue);
        sc.close();
    }
}