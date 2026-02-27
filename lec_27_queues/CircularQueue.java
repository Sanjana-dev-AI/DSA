class CircularQueue {
  private int[] arr;
  private int front, rear, size, count;

  public CircularQueue(int k) {
    size = k;
    arr = new int[k];
    front = 0;
    rear = -1;
    count = 0;
  }

  public void enqueue(int val) {
    if (count == size) {
      System.out.println("Queue is full");
      return;
    }
    rear = (rear + 1) % size;
    arr[rear] = val;
    count++;
  }

  public int dequeue() {
    if (count == 0) {
      System.out.println("Queue is empty");
      return -1;
    }
    int val = arr[front];
    front = (front + 1) % size;
    count--;
    return val;
  }

  public void display() {
    if (count == 0) {
      System.out.println("Queue is empty");
      return;
    }
    for (int i = 0; i < count; i++) {
      System.out.print(arr[(front + i) % size] + " ");
    }
    System.out.println();
  }
}
