import java.util.*;
public class Linked_HashSet {
public static void main(String args[]){
  LinkedHashSet<String> cities = new LinkedHashSet<>();
  cities.add("delhi");
  cities.add("lucknow");
  cities.add("Noida");
  System.out.println(cities);
  cities.remove("delhi");
  System.out.println(cities);
}
}