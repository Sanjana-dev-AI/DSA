import java.util.ArrayList;

public class StackExample {

    static class Stack {
        static ArrayList<Integer> stack = new ArrayList<>();

        // isEmpty
        public static boolean isEmpty() {
            return stack.size() == 0;
        }

        // push
        public static void push(int data) {
            stack.add(data);
        }

        // pop
        public static int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = stack.get(stack.size() - 1);
            stack.remove(stack.size() - 1);
            return top;
        }

        // peek
        public static int peek() {
            if (isEmpty()) {
                return -1;
            }
            return stack.get(stack.size() - 1);
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println(s.peek()); // 30
        System.out.println(s.pop());  // 30
        System.out.println(s.peek()); // 20
    }
}