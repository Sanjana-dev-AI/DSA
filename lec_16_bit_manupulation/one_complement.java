/*
binary one's complement(~):
msb are use to find the singh
0---> postive
1--->negative
rule:
**********************
~0=1
~1=0
***********************
example:5=0000101
      ~5= 1111010
      1's complement=0000101
                          +1
                         111

 */
import java.util.*;
public class one_complement{
  public static void main(String arg[])
  {
    System.out.println((~5));//-6
  }

}