import  java.util.*;
public class Lca2 {
    static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static boolean getPath(Node root,int n,ArrayList<Node> path){

        if(root==null){
          return false;
        }
  path.add(root);
  if(root.data==n){
    return true;
  }
  boolean foundLeft=getPath(root.left, n, path);
  boolean foundRight=getPath(root.right, n, path);
  if(foundLeft || foundRight){
    return true;
  }
  //backtracking
  path.remove(path.size()-1);
  return false;
    }

    public static Node lca(Node root,int n1,int n2){
      ArrayList<Node> path1=new ArrayList<>();
      ArrayList<Node> path2=new ArrayList<>();

      getPath(root,n1,path1);
      getPath(root,n2,path2);
      //last common ancestor
      int i=0;
      for(;i<path1.size() && i<path2.size();i++){
        if(path1.get(i) != path2.get(i)){
            break;
        }
      }
      //last common ancestor is at index i-1
      Node lcaNode = path1.get(i-1);
      return lcaNode;
    }









    // second method to  find a lowest common ancestor
    public static Node lca2(Node root,int n1,int n2){
        if(root==null){
            return null;
        }
        if(root.data==n1 || root.data==n2){
            return root;
        }
        Node leftLca=lca2(root.left, n1, n2);
        Node rightLca=lca2(root.right, n1, n2);
        if(rightLca==null){
            return leftLca;
        }
        if(leftLca==null){
            return rightLca;
        }
        return root;
    }


    public static void main(String args[]){
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);

        int n1=4,n2=3;
        System.out.println(lca(root, n1, n2).data);
    }
}