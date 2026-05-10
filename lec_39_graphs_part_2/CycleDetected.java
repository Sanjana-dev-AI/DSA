import java.util.*;

public class CycleDetected {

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

    // Create Graph
    public static void createGraph(ArrayList<Edges>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // 0 vertex
        graph[0].add(new Edges(0, 1, 1));
        graph[0].add(new Edges(0, 2, 1));

        // 1 vertex
        graph[1].add(new Edges(1, 0, 1));
        graph[1].add(new Edges(1, 3, 1));

        // 2 vertex
        graph[2].add(new Edges(2, 0, 1));
        graph[2].add(new Edges(2, 4, 1));

        // 3 vertex
        graph[3].add(new Edges(3, 1, 1));
        graph[3].add(new Edges(3, 4, 1));
        graph[3].add(new Edges(3, 5, 1));

        // 4 vertex
        graph[4].add(new Edges(4, 2, 1));
        graph[4].add(new Edges(4, 3, 1));
        graph[4].add(new Edges(4, 5, 1));

        // 5 vertex
        graph[5].add(new Edges(5, 3, 1));
        graph[5].add(new Edges(5, 4, 1));
        graph[5].add(new Edges(5, 6, 1));

        // 6 vertex
        graph[6].add(new Edges(6, 5, 1));
    }

    // detected cycle in graph
    public static void detectCycle(ArrayList<Edges>[] graph) {

        boolean vis[] = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {

            if (!vis[i]) {

                if (detectCycleUtil(graph, vis, i, -1)) {

                    System.out.println("cycle is detected");
                    return;
                }
            }
        }

        System.out.println("cycle is not detected");
    }
public static boolean detectCycleUtil(ArrayList<Edges>[] graph, boolean vis[], int curr, int parent){
  vis[curr]=true;
  for(int i=0;i<graph[curr].size();i++){
    Edges e=graph[curr].get(i);
    //case1 if vertex is not visited
    if(!vis[e.dest]){
      if(detectCycleUtil(graph, vis, e.dest, curr)){
        return true;
      }
    }//case2 if vertex is visited and it is not parent
    else if(e.dest!=parent){
      return true;
    }
  }
//case3 if vertex is visited and it is parent then we will ignore it and continue

  return false;


    
}


    // BFS
    public static void bfs(ArrayList<Edges>[] graph) {

        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[graph.length];

        q.add(0); // source

        while (!q.isEmpty()) {

            int curr = q.remove();

            if (!vis[curr]) {

                System.out.print(curr + " ");

                vis[curr] = true;

                for (int i = 0; i < graph[curr].size(); i++) {

                    Edges e = graph[curr].get(i);

                    q.add(e.dest);
                }
            }
        }
    }

    public static void dfs(ArrayList<Edges>[] graph, int curr, boolean vis[]) {

        System.out.print(curr + " ");
        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {

            Edges e = graph[curr].get(i);

            if (!vis[e.dest]) {
                dfs(graph, e.dest, vis);
            }
        }
    }

    public static void main(String args[]) {

        int v = 7;

        ArrayList<Edges>[] graph = new ArrayList[v];

        createGraph(graph);

        bfs(graph);

        System.out.println();

        detectCycle(graph);

        boolean vis[] = new boolean[graph.length];
    }
}