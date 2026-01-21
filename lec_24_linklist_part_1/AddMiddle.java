public class AddMiddle {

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

    // addMiddle method
    public void addMiddle(int idx, int data) {
        // step1=create new node
        Node newNode = new Node(data);

        //  extra comment: agar index 0 hai, to addFirst jaisa behave karega
        if (idx == 0) {
            newNode.next = head;
            head = newNode;

            //  extra comment: first node insert hua to tail bhi update
            if (tail == null) {
                tail = newNode;
            }
            return;
        }

        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }
        // i=idx-1; temp->prev
        newNode.next = temp.next;   //  nweNode fixed
        temp.next = newNode;

        // extra comment: agar last me insert hua, to tail update
        if (newNode.next == null) {
            tail = newNode;
        }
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
        AddMiddle ll = new AddMiddle();

        //  extra comment: pehle list banani padegi
        ll.addMiddle(0, 1);   // 1
        ll.addMiddle(1, 10);  // 1 -> 10
        ll.addMiddle(1, 4);   // 1 -> 4 -> 10

        ll.printList();
    }
}
