public class queueLinklist {

    static class Node {
        int data;
        Node next;   // FIX: int nahi, Node type

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Queue {
        static Node head = null;
        static Node tail = null;

        public static boolean isEmpty() {
            return head == null && tail == null;  // FIX: &&
        }

        // ADD (Enqueue)
        public static void add(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                head = tail = newNode;
                return;
            }

            tail.next = newNode;
            tail = newNode;
        }

        // REMOVE (Dequeue)
        public static int remove() {
            if (isEmpty()) {
                System.out.println("Empty Queue");
                return -1;
            }

            int front = head.data;

            // Single element case
            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
            }

            return front;
        }

        // PEEK
        public static int peek() {
            if (isEmpty()) {
                System.out.println("Empty Queue");
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {

        Queue.add(10);
        Queue.add(20);
        Queue.add(30);

        System.out.println("Removed: " + Queue.remove());
        System.out.println("Front: " + Queue.peek());
    }
}