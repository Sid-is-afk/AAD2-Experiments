package Exp4;

import java.util.*;

public class StronglyConnected {

    static void dfs(int v, boolean visited[], ArrayList<ArrayList<Integer>> graph)
    {
        visited[v]=true;

        for(int n:graph.get(v))
        {
            if(!visited[n])
                dfs(n,visited,graph);
        }
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Vertices: ");
        int v=sc.nextInt();

        System.out.print("Edges: ");
        int e=sc.nextInt();

        ArrayList<ArrayList<Integer>> graph=new ArrayList<>();
        ArrayList<ArrayList<Integer>> rev=new ArrayList<>();

        for(int i=0;i<v;i++)
        {
            graph.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        System.out.println("Enter edges:");

        for(int i=0;i<e;i++)
        {
            int src=sc.nextInt();
            int dest=sc.nextInt();

            graph.get(src).add(dest);
            rev.get(dest).add(src);
        }

        boolean visited[]=new boolean[v];

        dfs(0,visited,graph);

        for(int i=0;i<v;i++)
        {
            if(!visited[i])
            {
                System.out.println("Not Strongly Connected");
                return;
            }
        }

        Arrays.fill(visited,false);

        dfs(0,visited,rev);

        for(int i=0;i<v;i++)
        {
            if(!visited[i])
            {
                System.out.println("Not Strongly Connected");
                return;
            }
        }

        System.out.println("Graph is Strongly Connected");
        sc.close();
    }
}