public class FindAndRemoveNthNodeFromEnd {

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
//slow fast approach
public Node FindMid(Node head){// 
  Node slow=head;
  Node fast=head;
  while(fast!=null&& fast.next!=null){
    slow=slow.next;//+1
    fast.next.next;//+2
  }
  return slow;
}
    public boolean palidrom(){
      //
    }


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

    // remove last
    public int removeLast() {
        if (size == 0) {
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        // prev: i = size - 2
        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }

        int val = prev.next.data; // tail.data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    // remove element from end
    public void deleteNthFromEnd(int n) { // added n as parameter
        // calculate size
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if (n == sz) {
            head = head.next;
            size--;
            return; // removeFirst
        }

        // sz - n
        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        if (prev.next == null) {
            tail = prev;
        }
        size--;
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
    FindAndRemoveNthNodeFromEnd ll = new FindAndRemoveNthNodeFromEnd();

    ll.addFirst(1);
    ll.addFirst(4);

    System.out.print("Original list: ");
    ll.printList();

    ll.deleteNthFromEnd(1); // delete last node
    System.out.print("After deleting 1st from end: ");
    ll.printList();
}
}