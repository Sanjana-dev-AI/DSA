// operation in stack
// 1.push o(1)
// 2.pop o(1)
// 3.peek o(1)
// 4.isEmpty o(1)
// 5.size o(1)
// 6.display o(n)

class Stack {
    private int maxSize;
    private int[] stackArray;
    private int top;

    // Constructor
    public Stack(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
        top = -1;
    }

    // Push operation
    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }
        stackArray[++top] = value;
    }

    // Pop operation
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return stackArray[top--];
    }

    // Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return stackArray[top];
    }

    // Check if empty
    public boolean isEmpty() {
        return (top == -1);
    }

    // Check if full
    public boolean isFull() {
        return (top == maxSize - 1);
    }

    // Display stack
    public void display() {
        for (int i = top; i >= 0; i--) {
            System.out.print(stackArray[i] + " ");
        }
        System.out.println();
    }

    // Main method (testing)
    public static void main(String[] args) {
        Stack s = new Stack(5);

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        System.out.println("Popped: " + s.pop());
        System.out.println("Top element: " + s.peek());
    }
}