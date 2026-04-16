import java.util.*;

public class Weakest_Soldier {

    static class Row implements Comparable<Row> {  
        int idx;
        int soldier;

        public Row(int idx, int soldier) {
            this.idx = idx;
            this.soldier = soldier;
        }

        @Override
        public int compareTo(Row r2) {
            if (this.soldier == r2.soldier) {
                return this.idx - r2.idx;
            } else {
                return this.soldier - r2.soldier;
            }
        }
    }

    public static void main(String[] args) {
        int[][] mat = {
            {1, 1, 0, 0, 0},
            {1, 1, 1, 1, 0},
            {1, 0, 0, 0, 0},
            {1, 1, 0, 0, 0},
            {1, 1, 1, 1, 1}
        };

        PriorityQueue<Row> pq = new PriorityQueue<>();

        int k = 3;

        for (int i = 0; i < mat.length; i++) {
            int count = 0;
            for (int j = 0; j < mat[0].length; j++) {
                count += mat[i][j] == 1 ? 1 : 0;
            }
            pq.add(new Row(i, count));
        }

        for (int i = 0; i < k; i++) {
            System.out.println("Row: " + pq.remove().idx);
        }
    }
}