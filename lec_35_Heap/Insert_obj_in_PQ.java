import java.util.*;
class Insert_obj_in_PQ{
  static class Student implements Comparable<Student>{// overriding the compareTo method of Comparable interface
    String name;
    int rank;
    public Student(String name, int rank){// constructor
      this.name = name;
      this.rank = rank;
    }
    @Override
    public int compareTo(Student o){
      return this.rank - o.rank;// if this.rank is greater than o.rank then it will return positive value and if this.rank is smaller than o.rank then it will return negative value and if both are equal then it will return 0
    }
  }
  public static void main(String[] args) {
    PriorityQueue<Student> pq = new PriorityQueue<>();
    pq.add(new Student("Alice", 3));
    pq.add(new Student("Bob", 1));
    pq.add(new Student("Charlie", 2));
    while(!pq.isEmpty()){
     
      System.out.println(pq.peek().name + " with rank " + pq.peek().rank);
      pq.remove();
    }
  }
}