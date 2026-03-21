import java.util.*;

public class interleave {

  public static void interLeave(Queue<Integer> q) {

    Queue<Integer> firstHalf = new LinkedList<>(); // correct implementation

    int size = q.size();

    // Step 1: store first half in another queue
    for (int i = 0; i < size / 2; i++) {
      firstHalf.add(q.remove());
    }

    // Step 2: interleave both halves
    while (!firstHalf.isEmpty()) {
      q.add(firstHalf.remove()); // add from first half
      q.add(q.remove());         // add from second half
    }
  }

  public static void main(String[] args) {

    Queue<Integer> q = new LinkedList<>(); // fix here

    // adding elements
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.add(5);
    q.add(6);
    q.add(7);
    q.add(8);
    q.add(9);
    q.add(10);

    interLeave(q);

    // print queue
    while (!q.isEmpty()) {
      System.out.print(q.remove() + " ");
    }

    System.out.println();
  }
}