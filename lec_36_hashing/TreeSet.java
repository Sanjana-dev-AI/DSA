import java.util.*;
public class TreeSet {
  public static void main(String args[]){
    java.util.TreeSet<String> cities = new java.util.TreeSet<>();
    cities.add("delhi");
    cities.add("lucknow");
    cities.add("Noida");
    System.out.println(cities);
    cities.remove("delhi");
    System.out.println(cities);
  }
}