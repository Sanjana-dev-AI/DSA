import java.util.*;

public class K_level{
    static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    // Original method
    public static void printKLevel(Node root, int level,int k){
      if(root==null){
        return;
      }
      if(level==k){
        System.out.print(root.data+" ");
        return;
      }
     K_level(root.left,level+1,k);
     K_level(root.right,level+1,k);
    } 
    public static void K_level(Node root,int level,int k){
        printKLevel(root, level, k);
    }

    public static void main(String args[]){
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);

        int k=2;
        printKLevel(root,1,k);
    }
}