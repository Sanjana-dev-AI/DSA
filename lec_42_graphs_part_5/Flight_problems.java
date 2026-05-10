import java.util.*;

public class Flight_problems {

static class Edges {
int src;
int dest;
int wt;

public Edges(int s,int d,int w) {
this.src=s;
this.dest=d;
this.wt=w;
}
}

public static void createGraph(ArrayList<Edges>[] graph,int flights[][]) {

for(int i=0;i<graph.length;i++) {
graph[i]=new ArrayList<>();
}

for(int i=0;i<flights.length;i++) {

int src=flights[i][0];
int dest=flights[i][1];
int wt=flights[i][2];

graph[src].add(new Edges(src,dest,wt));
}
}

static class Info {

int v;
int cost;
int stops;

public Info(int v,int c,int s) {
this.v=v;
this.cost=c;
this.stops=s;
}
}

public static void cheapestFlight(int n,int flights[][],
int src,int dest,int k) {

ArrayList<Edges>[] graph=new ArrayList[n];

createGraph(graph,flights);

int dist[]=new int[n];

for(int i=0;i<n;i++) {

if(i!=src) {
dist[i]=Integer.MAX_VALUE;
}
}
Queue<Info> q=new LinkedList<>();
q.add(new Info(src,0,0));
while(!q.isEmpty()) {
Info curr=q.remove();
if(curr.stops>k) {
continue;
}
for(int i=0;i<graph[curr.v].size();i++) {
Edges e=graph[curr.v].get(i);
int u=e.src;
int v=e.dest;
int wt=e.wt;
if(
curr.cost+wt<dist[v] &&
curr.stops<=k) {
dist[v]=curr.cost+wt;
q.add(new Info(v,dist[v],curr.stops+1));
}
}
}
if(dist[dest]==Integer.MAX_VALUE) {
System.out.println(-1);
}
else {
System.out.println("Cheapest Cost = "+dist[dest]);
}
}
public static void main(String args[]) {
int n=4;
int flights[][]={
{0,1,100},
{1,2,100},
{2,3,100},
{1,3,600}
};
int src=0;
int dest=3;
int k=1;
cheapestFlight(n,flights,src,dest,k);
}
}