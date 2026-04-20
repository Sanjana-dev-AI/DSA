import java.util.*;   
public class Iteration_on_hashset {
  public static void main(String args[]) {
    HashSet<String> cities = new HashSet<>();
    cities.add("delhi");
    cities.add("lucknow");
    cities.add("Noida");
    // Iterator<String> it = cities.iterator(); 
    // while (it.hasNext()) {
    //   System.out.println(it.next());
    // }
    for (String city : cities) {
      System.out.println(city);
    }
}
}