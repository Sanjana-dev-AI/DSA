import java.util.*;

public class stack_using2_queue {

    static class Stack {

        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        // Check if empty
        public static boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        // Push (Costly Operation)
        public static void push(int data) {

            // Step 1: Always insert into empty queue
            if (q1.isEmpty()) {
                q1.add(data);

                // Move all elements from q2 to q1
                while (!q2.isEmpty()) {
                    q1.add(q2.remove());
                }
            } else {
                q2.add(data);

                // Move all elements from q1 to q2
                while (!q1.isEmpty()) {
                    q2.add(q1.remove());
                }
            }
        }

        // Pop
        public static int pop() {
            if (isEmpty()) {
                System.out.println("Stack is Empty");
                return -1;
            }

            if (!q1.isEmpty()) {
                return q1.remove();
            } else {
                return q2.remove();
            }
        }

        // Peek
        public static int peek() {
            if (isEmpty()) {
                System.out.println("Stack is Empty");
                return -1;
            }

            if (!q1.isEmpty()) {
                return q1.peek();
            } else {
                return q2.peek();
            }
        }
    }

    public static void main(String args[]) {

        Stack.push(1);
        Stack.push(2);
        Stack.push(3);

        while (!Stack.isEmpty()) {
            System.out.println(Stack.peek());
            Stack.pop();
        }
    }
}