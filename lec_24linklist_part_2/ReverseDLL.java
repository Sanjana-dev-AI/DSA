public class ReverseDLL {
  public class Node{
    int data;
    Node next;
    Node prev;
    public Node(int data){
      this.data=data;
      this.next=null;
      this.prev=null;

    }
  }
  public static int size;
  public static Node head;
  public static Node tail;

  //Remove first
  public static int removeFirst(){
    if(head==null){
      System.out.println("List is empty");
      return Integer.MIN_VALUE;
    }
    if(size==1){
      int val=head.data;
      head=tail=null;
      size--;
      return val;

    }
    int val=head.data;
    head=head.next;
    head.prev=null;
    size--;
    return val;
    
  }
// add
  public void addFirst(int data){
    Node newNode=new Node(data);
       size++;
    if(head==null){
      head=tail=newNode;
   
      return;
    }
    newNode.next=head;
    head.prev=newNode;
    head=newNode;
  }
  //print
  public static void print(){
    Node temp=head;
    while(temp!=null){
      System.out.print(temp.data+"->");
      temp=temp.next;
    }
    System.out.println("null");
    
  }
  public void reverse(){
    Node curr=head;
    Node prev=null;
    Node next;
    while(curr!=null){
     next=curr.next;
     curr.next=prev;
     curr.prev=next;
     prev=curr;
     curr=next;
    }
    head=prev;
  }
  public static void main(String args[]){
    ReverseDLL list=new ReverseDLL();
    list.addFirst(1);
    list.addFirst(2);
    list.addFirst(3);
    list.addFirst(4);
    list.addFirst(5);
    list.print();
    list.removeFirst();
    list.print();

    list.reverse();
    list.print();

  }

}