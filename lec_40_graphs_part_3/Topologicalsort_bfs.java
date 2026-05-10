import java.util.*;

public class Topologicalsort_bfs {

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

    // Calculate indegree
    public static void calcIndeg(ArrayList<Edges>[] graph, int indeg[]) {

        for (int i = 0; i < graph.length; i++) {

            for (int j = 0; j < graph[i].size(); j++) {

                Edges e = graph[i].get(j);
                indeg[e.dest]++;
            }
        }
    }

    // Topological Sort using BFS (Kahn's Algorithm)
    public static void topSort(ArrayList<Edges>[] graph) {

        int indeg[] = new int[graph.length];

        calcIndeg(graph, indeg);

        Queue<Integer> q = new LinkedList<>();

        // add nodes with indegree 0
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        // BFS
        while (!q.isEmpty()) {

            int curr = q.remove();

            System.out.print(curr + " ");

            for (int i = 0; i < graph[curr].size(); i++) {

                Edges e = graph[curr].get(i);

                indeg[e.dest]--;

                if (indeg[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }

        System.out.println();
    }

    public static void main(String args[]) {

        int v = 6;

        ArrayList<Edges>[] graph = new ArrayList[v];

        // initialize
        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        // Directed Acyclic Graph (DAG)

        graph[2].add(new Edges(2, 3, 1));

        graph[3].add(new Edges(3, 1, 1));

        graph[4].add(new Edges(4, 0, 1));
        graph[4].add(new Edges(4, 1, 1));

        graph[5].add(new Edges(5, 0, 1));
        graph[5].add(new Edges(5, 2, 1));

        // Topological Sort
        topSort(graph);
    }
}