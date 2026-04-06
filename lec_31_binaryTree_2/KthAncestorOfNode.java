import java.util.*;

public class KthAncestorOfNode {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    // get path from root to node
    public static boolean getPath(Node root, int n, ArrayList<Node> path) {
        if (root == null) return false;

        path.add(root);

        if (root.data == n) return true;

        if (getPath(root.left, n, path) || getPath(root.right, n, path)) {
            return true;
        }

        path.remove(path.size() - 1);
        return false;
    }

    // LCA using path method
    public static Node lca(Node root, int n1, int n2) {
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        int i = 0;
        for (; i < path1.size() && i < path2.size(); i++) {
            if (path1.get(i) != path2.get(i)) {
                break;
            }
        }

        return path1.get(i - 1);
    }

    // distance from root to node
    public static int lcaDistance(Node root, int n) {
        if (root == null) return -1;

        if (root.data == n) return 0;

        int leftDist = lcaDistance(root.left, n);
        int rightDist = lcaDistance(root.right, n);

        if (leftDist == -1 && rightDist == -1) return -1;
        else if (leftDist == -1) return rightDist + 1;
        else return leftDist + 1;
    }

   
    public static int KAncestor(Node root, int n, int k) {
        if (root == null) return -1;

        if (root.data == n) return 0;

        int left = KAncestor(root.left, n, k);
        int right = KAncestor(root.right, n, k);

        if (left == -1 && right == -1) {
            return -1;
        }

        int max = Math.max(left, right);

        if (max + 1 == k) {
            System.out.println("Kth Ancestor is: " + root.data);
        }

        return max + 1;
    }

    // min distance between two nodes
    public static int minDistance(Node root, int n1, int n2) {
        Node lcaNode = lca(root, n1, n2);

        int dist1 = lcaDistance(lcaNode, n1);
        int dist2 = lcaDistance(lcaNode, n2);

        return dist1 + dist2;
    }

    public static void main(String args[]) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        int n1 = 4, n2 = 5;

        System.out.println("LCA: " + lca(root, n1, n2).data);
        System.out.println("Min Distance: " + minDistance(root, n1, n2));

        int k = 2;
        KAncestor(root, 5, k);  // find 2nd ancestor of node 5
    }
}