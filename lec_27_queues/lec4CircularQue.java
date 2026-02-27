class lec4CircularQue {

    static int arr[];
    static int size;
    static int rear;
    static int front;

    // Constructor
    lec4CircularQue(int n) {
        arr = new int[n];
        size = n;
        rear = -1;
        front = -1;
    }

    // Queue is empty
    public static boolean isEmpty() {
        return rear == -1 && front == -1;
    }

    // Queue is full
    public static boolean isFull() {
        return (rear + 1) % size == front;
    }

    // Add function (Enqueue)
    public static void add(int data) {
        if (isFull()) {
            System.out.println("Queue is Full");
            return;
        }

        // First element insert
        if (front == -1) {
            front = 0;
        }

        rear = (rear + 1) % size;
        arr[rear] = data;
    }

    // Remove function (Dequeue)
    public static int remove() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }

        int result = arr[front];

        // If only one element
        if (rear == front) {
            rear = -1;
            front = -1;
        } else {
            front = (front + 1) % size;
        }

        return result;
    }

    // Peek function
    public static int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[front];
    }

    public static void main(String args[]) {
        lec4CircularQue q = new lec4CircularQue(5);

        add(10);
        add(20);
        add(30);
        while(!q.isEmpty()){
          System.out.println(q.peek());
          q.remove();
        }

        System.out.println("Removed: " + remove());
        System.out.println("Front Element: " + peek());
    }
}