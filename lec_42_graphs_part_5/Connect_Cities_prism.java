import java.util.*;
public class Connect_Cities_prism{
  static class Edges implements Comparable<Edges>{
   
    int dest;
    int cost;
    public Edges(int d,int c){
      this.dest=d;
      this.cost=c;
    }
    @Override
    public int compareTo(Edges e2){
      return this.cost-e2.cost;// increasing order
    }

  }
  public static int connectCities(int cities[][]){
    PriorityQueue<Edges> pq=new PriorityQueue<>();
    boolean vis[]=new boolean[cities.length];
    pq.add(new Edges(0,0));
    int finalCost=0;
    while(!pq.isEmpty()){
      Edges curr=pq.remove();
      if(!vis[curr.dest]){
        vis[curr.dest]=true;
        finalCost+=curr.cost;
        for(int i=0;i<cities.length;i++){
          if(cities[curr.dest][i]!=0){
            pq.add(new Edges(i,cities[curr.dest][i]));
          }
        }
      }
    }
return finalCost;
  }
  public static void main(String args[]){
 int cities[][]={
   {0,1,2,3,4},
   {1,0,5,0,7},
   {2,5,0,8,0},
   {3,0,8,0,6},
   {4,7,0,6,0}
    
  };
  System.out.println(connectCities(cities));
  }

}