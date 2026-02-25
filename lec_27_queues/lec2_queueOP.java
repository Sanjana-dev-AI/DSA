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
  }
}