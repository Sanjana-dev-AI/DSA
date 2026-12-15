class lec3_circularQueue{
  static class CircularQueue {
    private int[] arr;
    private int front, rear, size, count;

    CircularQueue(int k) {
      size = k;
      arr = new int[k];
      front = 0;
      rear = -1;
      count = 0;
    }

    void enqueue(int val) {
      if (count == size) {
        System.out.println("Queue is full");
        return;
      }
      rear = (rear + 1) % size;
      arr[rear] = val;
      count++;
    }

    int dequeue() {
      if (count == 0) {
        System.out.println("Queue is empty");
        return -1;
      }
      int val = arr[front];
      front = (front + 1) % size;
      count--;
      return val;
    }

    void display() {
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

  public static void main(String[] args) {
    CircularQueue q=new CircularQueue(5);
    q.enqueue(10);
    q.enqueue(20);
    q.enqueue(30);
    q.enqueue(40);
    q.enqueue(50);
    q.display();
    System.out.println(q.dequeue());
    System.out.println(q.dequeue());
    q.display();
  }
}