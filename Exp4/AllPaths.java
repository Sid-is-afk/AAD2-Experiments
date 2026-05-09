package Exp4;

import java.util.*;

public class AllPaths {

    static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
    static boolean visited[];

    static void findPaths(int src, int dest, List<Integer> path)
    {
        visited[src] = true;
        path.add(src);

        if(src == dest)
        {
            System.out.println(path);
        }
        else
        {
            for(int n : graph.get(src))
            {
                if(!visited[n])
                    findPaths(n, dest, path);
            }
        }

        path.remove(path.size()-1);
        visited[src] = false;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Vertices: ");
        int v = sc.nextInt();

        System.out.print("Edges: ");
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

        System.out.print("Source: ");
        int s = sc.nextInt();

        System.out.print("Destination: ");
        int d = sc.nextInt();

        findPaths(s,d,new ArrayList<>());
        sc.close();
    }
}
