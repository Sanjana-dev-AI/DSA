class lec2_queueOP {
  static class queue{
    static int arr[];
    static int size;
    static int rear=-1;
    queue(int n){
      arr=new int[n];
      size=n;
      rear=-1;
    }
    public static boolean isEmpty(){
      return rear==-1;
    }
    // add function
    public static void add(int data)
    {
      if(rear==size-1){
        System.out.println("queue is full");
        return;
      }
      rear=rear+1;
      arr[rear]=data;
    }
// remove function
    public static int remove(){
      if(isEmpty()){
        System.out.println("queue is empty");
        return -1;
      }
      int front=arr[0];
      // shift all elements to the left
      for(int i=0; i<rear; i++){
        arr[i]=arr[i+1];
      }
      rear=rear-1;
      return front;
    }
    // peek function
    public static int peek(){
      if(isEmpty()){
        System.out.println("queue is empty");
        return -1;
      }
      return arr[0];
    }

  }
  public static void main(String args[]){
    queue q=new queue(5);
    System.out.println(q.isEmpty());
    q.add(1);
    q.add(2);
    q.add(3);
    System.out.println("Elements in queue:");
    for(int i=0; i<=q.rear; i++){
      System.out.print(q.arr[i]+" ");
    }
    System.out.println();
    System.out.println("Removed element: "+q.remove());
    System.out.println("Elements in queue after removal:");
    for(int i=0; i<=q.rear; i++){
      System.out.print(q.arr[i]+" ");
    }
    System.out.println();
    System.out.println("Peek element: "+q.peek());
    
  }
}