import java.util.*;
public class stackQueueUsingDeque{
  static class stack{
    Deque<Integer> dq=new LinkedList<>();
    public void push(int data){
      dq.addFirst(data);
    }

    public int pop(){
      return dq.removeFirst();
    }
    public int peek(){
      return dq.getFirst();
    }
  }
  
  public static void main(String args[]) {
    Stack s=new Stack();
    s.push(1);
    s.push(2);
    s.push(3);
    s.push(4);
    System.out.println("peek="+s.peek());
    System.out.println("pop="+s.pop());
    System.out.println("pop="+s.pop());
    System.out.println("pop="+s.pop());
     System.out.println("pop="+s.pop());
  }
}