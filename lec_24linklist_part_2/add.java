import java.util.*;
class add{
  public static void main(String[]args){
    //create
    LinkedList<Integer> list = new LinkedList<>();
    // add
    list.add(3);
    list.add(5);
    list.add(7);
    System.out.println(list);
    // delete
    list.remove(1);
    System.out.println(list);
   
  }
}