import java.util.*;

public class Dijkstra {

    static class Edges {
        int src;
        int dest;
        int wt;

        public Edges(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    static class pair implements Comparable<pair> {

        int n;
        int path;

        public pair(int n, int path) {
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(pair p2) {
            return this.path - p2.path;
        }
    }

    public static void dijkstra(ArrayList<Edges>[] graph, int src, int dest) {

        int dist[] = new int[graph.length];

        for (int i = 0; i < dist.length; i++) {

            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        boolean vis[] = new boolean[graph.length];

        PriorityQueue<pair> pq = new PriorityQueue<>();

        pq.add(new pair(src, 0));

        while (!pq.isEmpty()) {

            pair curr = pq.remove();

            if (!vis[curr.n]) {

                vis[curr.n] = true;

                // neighbours
                for (int i = 0; i < graph[curr.n].size(); i++) {

                    Edges e = graph[curr.n].get(i);
                 
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if (dist[u] + wt < dist[v]) {

                        dist[v] = dist[u] + wt;

                        pq.add(new pair(v, dist[v]));
                    }
                }
            }
        }

        // print shortest path from src to dest
        for (int i = 0; i < dist.length; i++) {

            System.out.println(src + " to " + i +
                    " distance is " + dist[i]);
        }

        System.out.println();

        System.out.println("Shortest distance from "
                + src + " to " + dest + " = " + dist[dest]);
    }

    public static void main(String args[]) {

        int v = 6;

        ArrayList<Edges>[] graph = new ArrayList[v];

        // initialize
        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[2].add(new Edges(2, 3, 1));

        graph[3].add(new Edges(3, 1, 1));

        graph[4].add(new Edges(4, 0, 1));
        graph[4].add(new Edges(4, 1, 1));

        graph[5].add(new Edges(5, 0, 1));
        graph[5].add(new Edges(5, 2, 1));

        dijkstra(graph, 5, 1);
    }
}