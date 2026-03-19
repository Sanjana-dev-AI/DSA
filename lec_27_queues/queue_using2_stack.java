import java.util.*;

class queue_using2_stack {

    static class Queue {

        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        // Check empty
        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        // Add element (Costly)
        public static void add(int data) {

            // Step 1: s1 ke saare elements s2 me daalo
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            // Step 2: naya element s1 me daalo
            s1.push(data);

            // Step 3: s2 ke saare elements wapas s1 me daalo
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        // Remove element
        public static int remove() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return s1.pop();
        }

        // Peek
        public static int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return s1.peek();
        }
    }

    public static void main(String args[]) {

        Queue.add(1);
        Queue.add(2);
        Queue.add(3);

        while (!Queue.isEmpty()) {
            System.out.println(Queue.peek());
            Queue.remove();
        }
    }
}