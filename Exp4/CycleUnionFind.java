package Exp4;

import java.util.*;

public class CycleUnionFind {

    static int parent[];

    static int find(int i)
    {
        if(parent[i]==i)
            return i;
        return find(parent[i]);
    }

    static void union(int x,int y)
    {
        int xset = find(x);
        int yset = find(y);
        parent[xset] = yset;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Vertices: ");
        int v = sc.nextInt();

        System.out.print("Edges: ");
        int e = sc.nextInt();

        parent = new int[v];

        for(int i=0;i<v;i++)
            parent[i]=i;

        boolean cycle=false;

        System.out.println("Enter edges:");

        for(int i=0;i<e;i++)
        {
            int u=sc.nextInt();
            int w=sc.nextInt();

            int x=find(u);
            int y=find(w);

            if(x==y)
                cycle=true;
            else
                union(x,y);
        }

        if(cycle)
            System.out.println("Cycle detected");
        else
            System.out.println("No cycle");
        sc.close();
    }
}