import java.util.*;

public class BellmanFord {

    static class Edge {

        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {

            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Bellman Ford Algorithm
    public static void bellmanFord(ArrayList<Edge> graph, int V, int src) {

        int dist[] = new int[V];

        // initialize
        for (int i = 0; i < V; i++) {

            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        // Relax edges V-1 times
        for (int i = 0; i < V - 1; i++) {

            for (int j = 0; j < graph.size(); j++) {

                Edge e = graph.get(j);

                int u = e.src;
                int v = e.dest;
                int wt = e.wt;

                if (dist[u] != Integer.MAX_VALUE &&
                        dist[u] + wt < dist[v]) {

                    dist[v] = dist[u] + wt;
                }
            }
        }

        // Print shortest distances
        for (int i = 0; i < dist.length; i++) {

            System.out.println(src +
                    " to " + i +
                    " distance = " + dist[i]);
        }
    }

    public static void main(String args[]) {

        int V = 5;

        ArrayList<Edge> graph = new ArrayList<>();

        // graph creation

        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));

        graph.add(new Edge(1, 2, -4));

        graph.add(new Edge(2, 3, 2));

        graph.add(new Edge(3, 4, 4));

        graph.add(new Edge(4, 1, -1));

        // source = 0
        bellmanFord(graph, V, 0);
    }
}