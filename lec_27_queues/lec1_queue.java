class lec1_queue{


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



  }
  public static void main(String args[]){
    queue q=new queue(5);
    System.out.println(q.isEmpty());
  }
}