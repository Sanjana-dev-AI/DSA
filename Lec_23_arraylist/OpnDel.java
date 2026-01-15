 import java.util.ArrayList;
  public class OpnDel{
    public static void main(String args[]){
      ArrayList<Integer> list=new ArrayList<>();
      list.add(1);
      list.add(2);
      list.add(3);
      System.out.println(list);
      //delete operation
      list.remove(2);
      System.out.println(list);

    }

 }