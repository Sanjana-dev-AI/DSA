public class DeleteLast {

    // Node class
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;
// add first method (ERROR FIX)
public void addFirst(int data) {
    Node newNode = new Node(data);
    size++;

    if (head == null) {
        head = tail = newNode;
        return;
    }

    newNode.next = head;
    head = newNode;
}

//remove last
public int removeLast(){
  if(size==0){
    System.out.println("ll is empty");
    return Integer.MIN_VALUE;
  }
  else if(size==1){
    int val=head.data;
    head=tail=null;
    size=0;;
    return val;
  }
  // prev:i=size-
  Node prev=head;
  for(int i=0;i<size-2;i++){
    prev=prev.next;
  }
  int val=prev.next.data;// tail.data
prev.next=tail;
tail=prev;
size--;
return val;
}


// remove element from end
public void deleteNthFromEnd(){
  //calculate
}

// print linked list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String args[]) {
       DeleteLast  ll = new DeleteLast ();   //  class name fixed


        ll.addFirst(1);
        ll.addFirst(4);
        ll.removeLast ();

        ll.printList();
    }
}
