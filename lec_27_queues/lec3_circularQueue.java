class lec3_circularQueue{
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