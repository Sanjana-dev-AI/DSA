import java.util.*;

public class Kruskal_algo {

    static int n = 7;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    static class Edges implements Comparable<Edges> {
        int src;
        int dest;
        int cost;

        Edges(int s, int d, int c) {
            this.src = s;
            this.dest = d;
            this.cost = c;
        }

        @Override
        public int compareTo(Edges e2) {
            return this.cost - e2.cost;
        }
    }

    public static void init() {
        for (int i = 0; i < n; i++) {
            par[i] = i;
        }
    }

    public static int find(int x) {
        if (par[x] == x) {
            return x;
        }

        return par[x] = find(par[x]);
    }

    public static void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if (rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        }

        else if (rank[parA] < rank[parB]) {
            par[parA] = parB;
        }

        else {
            par[parB] = parA;
        }
    }

    public static void kruskalsMST(ArrayList<Edges> edges, int v) {

        Collections.sort(edges);

        int mstCost = 0;
        int count = 0;

        for (int i = 0; count < v - 1; i++) {

            Edges curr = edges.get(i);

            int parA = find(curr.src);
            int parB = find(curr.dest);

            if (parA != parB) {

                union(parA, parB);

                mstCost += curr.cost;
                count++;
            }
        }

        System.out.println("MST Cost: " + mstCost);
    }

    public static void main(String args[]) {

        init();

        int v = 4;

        ArrayList<Edges> edges = new ArrayList<>();

        edges.add(new Edges(0, 1, 10));
        edges.add(new Edges(0, 2, 15));
        edges.add(new Edges(0, 3, 30));
        edges.add(new Edges(1, 3, 40));
        edges.add(new Edges(2, 3, 50));

        kruskalsMST(edges, v);
    }
}