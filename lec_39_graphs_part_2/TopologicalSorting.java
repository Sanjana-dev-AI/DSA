import java.util.*;

public class TopologicalSorting {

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
public static void topSort(ArrayList<Edges>[] graph) {
  boolean vis[]=new boolean [graph.length];
  Stack<Integer> s=new Stack<>();
  for(int i=0;i<graph.length;i++){
    if(!vis[i]){
      topSortUtil(graph,vis,i,s);
    }
  }
  while(!s.isEmpty()){
    System.out.print(s.pop()+" ");
  }
}
public static void topSortUtil(ArrayList<Edges>[] graph,boolean vis[],int curr,Stack<Integer> s){
  vis[curr]=true;
  for(int i=0;i<graph[curr].size();i++){
    Edges e=graph[curr].get(i);
    if(!vis[e.dest]){
      topSortUtil(graph,vis,e.dest,s);
    }
    
  }
  s.push(curr);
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
        System.out.println("");
        topSort(graph);

        System.out.println("");
        // print graph
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < graph[i].size(); j++) {
                Edges e = graph[i].get(j);
                System.out.println(e.src + " -> " + e.dest + " wt = " + e.wt);
            }
        }
    }
}