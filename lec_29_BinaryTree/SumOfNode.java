public class SumOfNode {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data =data;
            this.left = null;
            this.right = null;
        }
    }

    static int idx = -1;

    public static Node BuildTree(int nodes[]) {
        idx++;

        if (nodes[idx] == -1) {
            return null;
        }

        Node newNode = new Node(nodes[idx]);
        newNode.left = BuildTree(nodes);
        newNode.right = BuildTree(nodes);

        return newNode;
    }
    public static int sum(Node root){
    if(root == null){
        return 0;
    }

    int lh = sum(root.left);    
    int rh = sum(root.right); 
    return lh + rh + root.data; 
}
    public static void main(String args[]) {
      Node root=new Node(1);
      root.left=new Node(2);
      root.right=new Node(3);
      root.left.left=new Node(4);
      root.left.right=new Node(5);
      root.right.left=new Node(6);
      root.right.right=new Node(7);
      System.out.println(sum(root));
    }
}