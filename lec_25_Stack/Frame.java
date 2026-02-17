import java.util.Stack;   // Import Java built-in Stack class

public class Frame {

    public static void main(String[] args) {

        // Create a stack of Integer type
        Stack<Integer> stack = new Stack<>();

        // -------- PUSH OPERATION --------
        // Adding elements to the top of the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Display entire stack
        // Output will be [10, 20, 30]
        System.out.println("Stack elements: " + stack);

        // -------- POP OPERATION --------
        // Removes and returns the top element (LIFO)
        System.out.println("Popped element: " + stack.pop());

        // -------- PEEK OPERATION --------
        // Returns top element without removing it
        System.out.println("Top element: " + stack.peek());

        // -------- isEmpty OPERATION --------
        // Checks whether stack is empty or not
        System.out.println("Is Stack Empty? " + stack.isEmpty());
    }
}