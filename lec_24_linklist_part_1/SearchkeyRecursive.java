public class SearchkeyRecursive {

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

     public int helper(Node head,int key){
      if(head==null){
        return -1;
      }
      if(head.data==key){
        return 0;
      }
      int idx=helper(head.next,key);
      if(idx==-1){
        return -1;
      }
      return idx+1;
     }
     public int recSearch(int key){
      return helper(head,key);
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
       SearchkeyRecursive ll = new SearchkeyRecursive();   // class name FIX

        ll.addFirst(1);
        ll.addFirst(4);
        ll.addFirst(10);

        ll.printList();
        System.out.println(ll.recSearch(1));
    }
}
