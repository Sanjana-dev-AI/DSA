public class SizeOfLinkedList{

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
    public static int size = 0;


    // addLast method
    public void addLast(int data) {
        // step1=create new node
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }
        
       // step2-
       tail.next=newNode;//link

        //step3-
        tail=newNode;
        size++;
      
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
      SizeOfLinkedList ll = new SizeOfLinkedList();  //  class name fixed

        ll.addLast(1);
        ll.addLast(4);
        ll.addLast(10);

        ll.printList();
        System.out.println(ll.size);
    }
}
