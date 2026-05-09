package Exp5;
import java.util.*;

public class Prims {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        int[][] graph = new int[n][n];

        System.out.println("Enter adjacency matrix (0 if no edge):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        boolean[] visited = new boolean[n];
        visited[0] = true;

        int totalCost = 0;

        System.out.println("Edges in MST:");

        for (int i = 0; i < n - 1; i++) {
            int min = Integer.MAX_VALUE;
            int x = 0, y = 0;

            for (int j = 0; j < n; j++) {
                if (visited[j]) {
                    for (int k = 0; k < n; k++) {
                        if (!visited[k] && graph[j][k] != 0 && graph[j][k] < min) {
                            min = graph[j][k];
                            x = j;
                            y = k;
                        }
                    }
                }
            }

            System.out.println(x + " - " + y + " : " + min);
            totalCost += min;
            visited[y] = true;
        }

        System.out.println("Total Cost = " + totalCost);
    }
}