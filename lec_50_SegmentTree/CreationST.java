import java.util.Arrays;

public class CreationST {

    static int tree[];

    public static void init(int num[]) {
        tree = new int[4 * num.length];
    }

    public static int buildST(int num[], int i, int start, int end) {

        // Leaf node
        if (start == end) {
            tree[i] = num[start];
            return tree[i];
        }

        int mid = (start + end) / 2;
        int left = buildST(num, 2 * i + 1, start, mid);
        int right = buildST(num, 2 * i + 2, mid + 1, end);
        tree[i] = tree[2 * i + 1] + tree[2 * i + 2];
        return tree[i];
    }
    public static int getSumUtil(int i, int si, int sj, int qi, int qj) {
        // No overlap
        if (qj < si || qi > sj) {
            return 0;
        }
        // Complete overlap
        else if (si >= qi && sj <= qj) {
            return tree[i];
        }
        // Partial overlap
        else {
            int mid = (si + sj) / 2
            int left = getSumUtil(2 * i + 1, si, mid, qi, qj);
            int right = getSumUtil(2 * i + 2, mid + 1, sj, qi, qj);
            return left + right;
        }
    }
    public static int getSum(int num[], int qi, int qj) {
        int n = num.length;
        return getSumUtil(0, 0, n - 1, qi, qj);
    }
    public static void main(String args[]) {
        int num[] = {1, 2, 3, 4, 5, 6, 7, 8};
        int n = num.length;
        init(num);
        buildST(num, 0, 0, n - 1);
        for (int i = 0; i < tree.length; i++) {
            System.out.print(tree[i] + " ");
        }
        System.out.println();
        System.out.println(getSum(num, 2, 5));
    }
}