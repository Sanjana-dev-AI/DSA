import java.util.*;
class TopviewsOfTree{
     Node root;
     class Node{
         int data;
         Node left;
         Node right;
         Node(int data){
             this.data=data;
             this.left=null;
             this.right=null;
         }
     }
     static class  Info{
          Node node;
          int hd;
          Info(Node node,int hd){
              this.node=node;
              this.hd=hd;
          }

     }
     public static void TopviewsOfTree(Node root){
       //level order traversal
       <Queue<Info> q=new LinkedList<>();
        HashSet<Integer,Node> set=new HashSet<>();
        int min=0,max=0;
        q.add(new Info(root,0));
        q.add(null);
        while(!q.isEmpty()){
            Info curr=q.remove();
            if(curr==null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }
           if(comp.oomtaimer(key))
            else{
                if(!set.contains(curr.hd)){
                    set.add(curr.hd,curr.node);
                    min=Math.min(min,curr.hd);
                    max=Math.max(max,curr.hd);
                }
                if(curr.node.left!=null){
                    q.add(new Info(curr.node.left,curr.hd-1));
                }
                if(curr.node.right!=null){
                    q.add(new Info(curr.node.right,curr.hd+1));
                }
            }
        }
     }
public class void main(String []args){
  Node root=new Node(1);
  root.left=new Node(2);
  root.right=new Node(3);
  root.left.left=new Node(4);
  root.left.right=new Node(5);
  root.right.left=new Node(6);
  root.right.right=new Node(7);
}
}