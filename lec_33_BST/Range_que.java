import java.util.*;

public class Range_que {

  static class Node {
    int data;
    Node left, right;

    Node(int data) {
      this.data = data;
      this.left = null;
      this.right = null;
    }
  }

  public static Node insert(Node root, int val) {
    if (root == null) {
      return new Node(val);
    }
    if (val < root.data) {
      root.left = insert(root.left, val);
    } else {
      root.right = insert(root.right, val);
    }
    return root;
  }

  public static void inorder(Node root) {
    if (root == null) return;
    inorder(root.left);
    System.out.print(root.data + " ");
    inorder(root.right);
  }

  public static Node delete(Node root, int val) {
    if (root == null) return null;

    if (val < root.data) {
      root.left = delete(root.left, val);
    } else if (val > root.data) {
      root.right = delete(root.right, val);
    } else {
      if (root.left == null && root.right == null) return null;

      if (root.left == null) return root.right;
      if (root.right == null) return root.left;

      Node IS = root.right;
      while (IS.left != null) {
        IS = IS.left;
      }

      root.data = IS.data;
      root.right = delete(root.right, IS.data);
    }
    return root;
  }

  // RANGE FUNCTION
  public static void printInRange(Node root, int k1, int k2) {
    if (root == null) return;

    if (root.data > k1) {
      printInRange(root.left, k1, k2);
    }

    if (root.data >= k1 && root.data <= k2) {
      System.out.print(root.data + " ");
    }

    if (root.data < k2) {
      printInRange(root.right, k1, k2);
    }
  }

  // PRINT PATH
  public static void printPath(ArrayList<Integer> path) {
    for (int i = 0; i < path.size(); i++) {
      System.out.print(path.get(i) + " -> ");
    }
    System.out.println("null");
  }

  // ROOT TO LEAF
  public static void printRoot2Leaf(Node root, ArrayList<Integer> path) {
    if (root == null) return;

    path.add(root.data);

    if (root.left == null && root.right == null) {
      printPath(path);
    }

    printRoot2Leaf(root.left, path);
    printRoot2Leaf(root.right, path);

    path.remove(path.size() - 1); // backtracking
  }





  public static boolean isValidBST(Node root,Node min, Node max){
    if(root==null){
      return true;
    }
    if(min !=null && root.data <=  min.data){
      return false;
    }
    else if(max !=null && root.data >= max.data){
      return false;
    }
    return isValidBST(root.left,min,root) && isValidBST(root.right,root,max);
  }

  public static void main(String args[]) {
    int values[] = {8, 5,3,3, 6, 10, 11};
    Node root = null;

    for (int i = 0; i < values.length; i++) {
      root = insert(root, values[i]);
    }

    System.out.print("Inorder: ");
    inorder(root);

    int k1 = 5, k2 = 10;
    System.out.print("\nNodes in range [" + k1 + ", " + k2 + "]: ");
    printInRange(root, k1, k2);

    //  ROOT TO LEAF CALL
    System.out.println("\nRoot to Leaf Paths:");
    printRoot2Leaf(root, new ArrayList<>());
      if(isValidBST(root,null,null)){
    System.out.println("This is a valid BST");
  } else {
    System.out.println("This is not a valid BST");
  }
  }
}