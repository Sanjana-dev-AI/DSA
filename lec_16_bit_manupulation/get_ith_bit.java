import java.util.*;
public class get_ith_bit{
  public static void main(String args[]){
    int i=5;
    int bitmask=1<<i;
    int n=5;
    if((bitmask&n)==0)
    {
      System.out.println("0 bit");
    }
    else
    {
       System.out.println("1 bit");
    }
  }

}