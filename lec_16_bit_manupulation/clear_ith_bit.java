import java.util.*;
public class clear_ith_bit{
  public static void main(String args[]){
    int i=1;
    int bitmask=1<<i;
    int n=10;
   int res=~(bitmask)&n;
       System.out.println(res);
    
  }

}