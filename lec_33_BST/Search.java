public class Search{
  static class Node{
    int data;
    Node left,right;
    Node(int data){///constructor
        this.data=data;
        this.left=null;
        this.right=null;
    }
  }

  public static Node insert(Node root, int val){
    if(root==null){
      return new Node(val);

    }
    if(val<root.data){
      // insert in left subtree
      root.left=insert(root.left,val);
    }else{
      root.right=insert(root.right,val);
    }
    return root;
  }
  public static void inorder(Node root){
    if(root==null){
      return;
    }
    inorder(root.left);
    System.out.print(root.data+" ");
    inorder(root.right);
  }


  //search in BST
  public static boolean search(Node root, int key){
    if(root==null){
      return false;
    }
    if(root.data==key){
      return true;
    }
    if(key<root.data){
      return search(root.left,key);
    }
    else{
      return search(root.right,key);
  }
  }

  public static void main(String args[]){
    int values[]={8,5,3,6,10,11};
    Node root=null;
    for(int i=0;i<values.length;i++){
      root=insert(root,values[i]);
    }
    inorder(root);
    if(search(root, 100)){
      System.out.println("\nKey found in BST");

}else{
      System.out.println("\nKey not found in BST");
    }
  }
}