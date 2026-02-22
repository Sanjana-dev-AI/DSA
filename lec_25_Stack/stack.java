// Stack implementation using Array
// Time Complexity:
// push()  -> O(1)
// pop()   -> O(1)
// peek()  -> O(1)
// isEmpty()-> O(1)
// size()  -> O(1)
// display()-> O(n)


class stack {
    private int maxSize;
    private int[] stackArray;
    private int top;

    // Constructor
    public stack(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
        top = -1;
    }

    // Push operation
    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow! Cannot push " + value);
            return;
        }
        stackArray[++top] = value;
    }

    // Pop operation
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack Underflow!");
        }
        return stackArray[top--];
    }

    // Peek operation
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is Empty!");
        }
        return stackArray[top];
    }

    // Check if empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check if full
    public boolean isFull() {
        return top == maxSize - 1;
    }

    // Size of stack
    public int size() {
        return top + 1;
    }

    // Display stack
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.print("Stack elements: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stackArray[i] + " ");
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        stack s = new stack(5);

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        System.out.println("Popped: " + s.pop());
        System.out.println("Top element: " + s.peek());
        System.out.println("Size: " + s.size());
    }
}