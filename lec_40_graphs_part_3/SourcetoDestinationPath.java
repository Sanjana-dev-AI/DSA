import java.util.*;

public class SourcetoDestinationPath{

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
public static void printAllPath(ArrayList<Edges>[] graph,int src,int dest,String path) {
  if(src==dest){
    System.out.println(path);
    return;
  }
  for(int i=0;i<graph[src].size();i++){
    Edges e=graph[src].get(i);
    printAllPath(graph,e.dest,dest,path+e.dest);
  }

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

        printAllPath(graph, 5, 1, "5");
    }
}