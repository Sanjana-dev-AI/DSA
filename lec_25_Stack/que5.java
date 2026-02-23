import java.util.*;
class que5{
  public static void main(String args[]){
    Stack<Integer> s=new Stack<>();
    s.push(1);
    s.push(2);
    s.push(3);
    s.push(4);

    System.out.print(s);
    System.out.println(s.peek());
    System.out.println(s.pop());
    System.out.print(s);
  }
}