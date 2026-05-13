import java.util.*;

public class Kosarajus_algo {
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

    public static void topSort(ArrayList<Edges>[] graph,int curr,boolean vis[],Stack<Integer> st) {
        vis[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edges e = graph[curr].get(i);
            if (!vis[e.dest]) {
                topSort(graph, e.dest, vis, st);
            }
        }
        st.push(curr);
    }

    public static void dfs(ArrayList<Edges>[] graph,int curr,boolean vis[]) {
        vis[curr] = true;
        System.out.print(curr + " ");
        for (int i = 0; i < graph[curr].size(); i++) {
            Edges e = graph[curr].get(i);
            if (!vis[e.dest]) {
                dfs(graph, e.dest, vis);
            }
        }
    }
    public static void kosaraju(ArrayList<Edges>[] graph, int v) {

        // Step 1 Topological Sort
        Stack<Integer> st = new Stack<>();

        boolean vis[] = new boolean[v];

        for (int i = 0; i < v; i++) {

            if (!vis[i]) {
                topSort(graph, i, vis, st);
            }
        }

        // Step 2 Reverse Graph
        ArrayList<Edges>[] revGraph = new ArrayList[v];

        for (int i = 0; i < v; i++) {
            revGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < v; i++) {

            for (int j = 0; j < graph[i].size(); j++) {

                Edges e = graph[i].get(j);

                revGraph[e.dest].add(new Edges(e.dest, e.src, e.wt));
            }
        }

        // Reset visited array
        vis = new boolean[v];

        // Step 3 DFS according to stack order

        while (!st.isEmpty()) {

            int curr = st.pop();

            if (!vis[curr]) {

                System.out.print("SCC -> ");

                dfs(revGraph, curr, vis);

                System.out.println();
            }
        }
    }

    public static void main(String args[]) {

        int v = 5;

        ArrayList<Edges>[] graph = new ArrayList[v];

        // initialize graph
        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edges(0, 1, 5));

        graph[1].add(new Edges(1, 0, 5));
        graph[1].add(new Edges(1, 2, 3));
        graph[1].add(new Edges(1, 3, 3));

        graph[2].add(new Edges(2, 1, 1));
        graph[2].add(new Edges(2, 3, 1));
        graph[2].add(new Edges(2, 4, 4));

        graph[3].add(new Edges(3, 1, 3));
        graph[3].add(new Edges(3, 2, 1));

        graph[4].add(new Edges(4, 2, 2));

        kosaraju(graph, v);
    }
}