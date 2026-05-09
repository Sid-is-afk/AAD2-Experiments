package Exp4;

import java.util.*;

public class BFSGraph {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter edges: ");
        int e = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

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

        boolean visited[] = new boolean[v];
        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        visited[0] = true;

        System.out.println("BFS Traversal:");

        while(!q.isEmpty())
        {
            int node = q.poll();
            System.out.print(node+" ");

            for(int n : graph.get(node))
            {
                if(!visited[n])
                {
                    visited[n] = true;
                    q.add(n);
                }
            }
        }
        sc.close();
    }
}