public class Delete {

  static class Node {
    int data;
    Node left, right;

    Node(int data) { // constructor
      this.data = data;
      this.left = null;
      this.right = null;
    }
  }

  // Insert in BST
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

  // Inorder Traversal
  public static void inorder(Node root) {
    if (root == null) {
      return;
    }
    inorder(root.left);
    System.out.print(root.data + " ");
    inorder(root.right);
  }

  // Search in BST
  public static boolean search(Node root, int key) {
    if (root == null) {
      return false;
    }
    if (root.data == key) {
      return true;
    }
    if (key < root.data) {
      return search(root.left, key);
    } else {
      return search(root.right, key);
    }
  }

  // Delete in BST
  public static Node delete(Node root, int val) {
    if (root == null) {
      return null;
    }

    if (val < root.data) {
      root.left = delete(root.left, val);
    } else if (val > root.data) {
      root.right = delete(root.right, val);
    } else {
      // Case 1: Leaf node
      if (root.left == null && root.right == null) {
        return null;
      }

      // Case 2: Single child
      if (root.left == null) {
        return root.right;
      } else if (root.right == null) {
        return root.left;
      }

      // Case 3: Two children
      Node IS = root.right; // inorder successor
      while (IS.left != null) {
        IS = IS.left;
      }

      root.data = IS.data;
      root.right = delete(root.right, IS.data);
    }

    return root;
  }

  public static void main(String args[]) {
    int values[] = {8, 5, 3, 6, 10, 11};
    Node root = null;

    for (int i = 0; i < values.length; i++) {
      root = insert(root, values[i]);
    }

    System.out.print("Inorder before deletion: ");
    inorder(root);

    // Search
    if (search(root, 10)) {
      System.out.println("\nKey found in BST");
    } else {
      System.out.println("\nKey not found in BST");
    }

    // Delete node
    root = delete(root, 10);

    System.out.print("Inorder after deletion: ");
    inorder(root);
  }
}