package Exp5;

import java.util.*;

class Edge implements Comparable<Edge> {
    int u, v, weight;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.weight = w;
    }

    public int compareTo(Edge e) {
        return this.weight - e.weight;
    }
}

public class Kruskal {
    static int[] parent;

    static int find(int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent[i]);
    }

    static void union(int u, int v) {
        parent[find(u)] = find(v);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        Edge[] edges = new Edge[e];

        System.out.println("Enter edges (u v weight):");
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            edges[i] = new Edge(u, v, w);
        }

        Arrays.sort(edges);

        parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;

        int totalCost = 0;

        System.out.println("Edges in MST:");

        for (Edge edge : edges) {
            if (find(edge.u) != find(edge.v)) {
                union(edge.u, edge.v);
                System.out.println(edge.u + " - " + edge.v + " : " + edge.weight);
                totalCost += edge.weight;
            }
        }

        System.out.println("Total Cost = " + totalCost);
    }
}