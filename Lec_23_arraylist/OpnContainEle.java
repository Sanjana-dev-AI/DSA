 import java.util.ArrayList;
  public class OpnContainEle {
    public static void main(String args[]){
      ArrayList<Integer> list=new ArrayList<>();
      list.add(1);
      list.add(2);
      list.add(3);
      list.add(1,5);//O(n)
      System.out.println(list);
      //set operation
      list.set(2,4);
      System.out.println(list);
      // contain element
      System.out.println(list.contains(1));
      System.out.println(list.contains(11));
     
    }

 }