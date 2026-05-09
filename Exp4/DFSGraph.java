package Exp4;

import java.util.*;

public class DFSGraph {

    static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
    static boolean visited[];

    static void dfs(int v)
    {
        visited[v] = true;
        System.out.print(v + " ");

        for(int n : graph.get(v))
        {
            if(!visited[n])
                dfs(n);
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter edges: ");
        int e = sc.nextInt();

        visited = new boolean[v];

        for(int i=0;i<v;i++)
            graph.add(new ArrayList<>());

        System.out.println("Enter edges:");

        for(int i=0;i<e;i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }

        System.out.println("DFS Traversal:");
        dfs(0);
        sc.close();
    }
}