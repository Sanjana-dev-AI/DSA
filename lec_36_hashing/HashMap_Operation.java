import java.util.*;
public class HashMap_Operation{
  public static void main(String args[]){
    // Creation of HashMap
  HashMap<String,Integer> hm=new HashMap<>();
  // Insertion
  hm.put("India", 100);
  hm.put("China", 150);
  hm.put("US", 50);
  System.out.println(hm);
  // get
   int populations=hm.get("India");
   System.out.println(populations);
   //contains key: it is check value is present or not
    System.out.println(hm.containsKey("India"));// true
    System.out.println(hm.containsKey("Pakistan"));// false

    // remove 
    System.out.println(hm.remove("US"));// 50
    System.out.println(hm);// {India=100, China=150}
    // size
    System.out.println(hm.size());// 2
    // isEmpty
    System.out.println(hm.isEmpty());// false
     // clear
     hm.clear();
     System.out.println(hm);// {}
     System.out.println(hm.isEmpty());// true
}
}