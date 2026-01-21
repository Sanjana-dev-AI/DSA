public class Reverse {

    public static class Node {
        int data;
        Node next;

        // constructor FIX
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public int Search(int key) {
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.data == key) {   // comparison FIX
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    // Revese code:O(n)
    public void reverse(){
      Node prev=null;
      Node curr=tail=head;
      Node next;

      while(curr!=null)
      {
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
      }
      head=prev;
    }

    // addFirst method
    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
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
        Reverse ll = new Reverse();   // class name FIX

        ll.addFirst(1);
        ll.addFirst(4);
        ll.addFirst(10);

        ll.printList();
        System.out.println(ll.Search(1));
        ll.reverse();
       ll.printList();

        

    }
}
