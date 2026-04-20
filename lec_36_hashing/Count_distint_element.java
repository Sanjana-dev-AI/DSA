import java.util.*;
public class Count_distint_element{
  public static void main(String args[]){
    int num[]={1,2,3,4,5,6,7,8,9,10,1,2,3};
    HashSet<Integer> set = new HashSet<>();
    for(int i=0;i<num.length;i++){
      set.add(num[i]);
    }
    System.out.println("Ans"+set.size());
  }
}