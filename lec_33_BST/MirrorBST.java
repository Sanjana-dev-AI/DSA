import java.util.*;

class MirrorBST {

  static class Node {
    int data;
    Node left, right;

    Node(int data) {
      this.data = data;
      this.left = null;
      this.right = null;
    }
  }

  //  Mirror function (correct place)
  public static Node createMirror(Node root) {
    if (root == null) return null;
    Node mirror = new Node(root.data);
    mirror.left = createMirror(root.right);
    mirror.right = createMirror(root.left);
    return mirror;
  }
  //  Inorder for printing
  public static void inorder(Node root) {
    if (root == null) return;
    inorder(root.left);
    System.out.print(root.data + " ");
    inorder(root.right);
  }
  public static void main(String args[]) {
    Node root = new Node(8);
    root.left = new Node(5);
    root.right = new Node(10);
    root.left.left = new Node(3);
    root.left.right = new Node(6);
    root.right.right = new Node(11);
    // Original Tree
    System.out.print("Original BST (Inorder): ");
    inorder(root);
    // Create Mirror
    Node mirrorRoot = createMirror(root);
    // Mirror Tree
    System.out.print("\nMirror BST (Inorder): ");
    inorder(mirrorRoot);
  }
}