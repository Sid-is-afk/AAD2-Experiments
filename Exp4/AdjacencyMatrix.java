package Exp4;

import java.util.*;

public class AdjacencyMatrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        int matrix[][] = new int[v][v];
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i=0;i<v;i++)
            list.add(new ArrayList<>());

        System.out.println("Enter edges (source destination):");

        for(int i=0;i<e;i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            matrix[src][dest] = 1;
            matrix[dest][src] = 1;

            list.get(src).add(dest);
            list.get(dest).add(src);
        }

        System.out.println("\nAdjacency Matrix:");

        for(int i=0;i<v;i++)
        {
            for(int j=0;j<v;j++)
                System.out.print(matrix[i][j]+" ");
            System.out.println();
        }

        System.out.println("\nAdjacency List:");

        for(int i=0;i<v;i++)
        {
            System.out.print(i+" -> ");
            for(int j : list.get(i))
                System.out.print(j+" ");
            System.out.println();
        }
        sc.close();
    }

}