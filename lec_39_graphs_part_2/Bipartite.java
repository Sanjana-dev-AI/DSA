import java.util.*;

public class Bipartite {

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
   public static boolean isBipartite(ArrayList<Edges>[]graph){
    int col[] = new int[graph.length];
    for(int i=0;i<col.length;i++){
        col[i]=-1;
    }
    Queue<Integer> q = new LinkedList<>();
    for(int i=0;i<col.length;i++){
      if(col[i]==-1){//BFS
      q.add(i);
      col[i]=0;//yellow
      while(!q.isEmpty()){
        int curr=q.remove();
        for(int j=0;j<graph[curr].size();j++){
          Edges e = graph[curr].get(j);
          if(col[e.dest]==-1){
            q.add(e.dest);
            col[e.dest]=1-col[curr];//red
          }else if(col[e.dest]==col[curr]){
            return false;// Not bipartite
          }
        }
      }

      }
    }
    return true;
   }
    public static void main(String args[]) {

        int v = 5;

        ArrayList<Edges>[] graph = new ArrayList[v];

        // initialize arraylist
        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        // at 0 vertex
        graph[0].add(new Edges(0, 1, 5));

        // 1 vertex
        graph[1].add(new Edges(1, 0, 5));
        graph[1].add(new Edges(1, 2, 3));
        graph[1].add(new Edges(1, 3, 3));

        // 2 vertex
        graph[2].add(new Edges(2, 1, 1));
        graph[2].add(new Edges(2, 3, 1));
        graph[2].add(new Edges(2, 4, 4));

        // 3 vertex
        graph[3].add(new Edges(3, 1, 3));
        graph[3].add(new Edges(3, 2, 1));

        // 4 vertex
        graph[4].add(new Edges(4, 2, 2));
        // 2's neighbour
        for (int i = 0; i < graph[2].size(); i++) {
            Edges e = graph[2].get(i);
            System.out.println(e.dest);
        }
        //Bipartite  graph
        System.out.println(isBipartite(graph));
        // print graph
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < graph[i].size(); j++) {
                Edges e = graph[i].get(j);
                System.out.println(e.src + " -> " + e.dest + " wt = " + e.wt);
            }
        }
    }
}