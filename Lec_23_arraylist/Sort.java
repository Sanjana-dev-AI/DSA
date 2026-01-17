// collections=class
// collection=interface
import java.util.ArrayList;
import java.util.Collections;
public class Sort{
  public static void main(String args[])
  {
    ArrayList<Integer>list =new ArrayList<>();
    list.add(4);
    list.add(1);
    list.add(0);
    list.add(9);
    list.add(4);
    System.out.println(list);
    Collections.sort(list);// sort in assending order
    System.out.println(list);
    //desending order
    Collections.sort(list,Collections.reverseOrder());// comarator -fn for build the logic
    System.out.println(list);
  }
}