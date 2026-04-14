import java.util.ArrayList;

public class Heap_insert {

  static class Heap {
    ArrayList<Integer> arr = new ArrayList<>();
    // INSERT (Min Heap)
    public void add(int data) {
      arr.add(data);
      int x = arr.size() - 1; // child
      int par = (x - 1) / 2;  // paren
      while (x > 0 && arr.get(x) < arr.get(par)) {//for max heap arr.get(x) > arr.get(par);
        // swap
        int temp = arr.get(x);
        arr.set(x, arr.get(par));
        arr.set(par, temp);
        x = par;
        par = (x - 1) / 2;
      }
    }

    public int getMin() {
      return arr.get(0);
    }

    // HEAPIFY (Min Heap)
    private void heapify(int i) {
      int left = 2 * i + 1;
      int right = 2 * i + 2;
      int minIndex = i;

      if (left < arr.size() && arr.get(left) < arr.get(minIndex)) //for max heap arr.get(left) > arr.get(minIndex);
       {
        minIndex = left;
      }

      if (right < arr.size() && arr.get(right) < arr.get(minIndex)) // for max heap arr.get(right) > arr.get(minIndex);
      {
        minIndex = right;
      }

      if (minIndex != i) {
        // swap
        int temp = arr.get(i);
        arr.set(i, arr.get(minIndex));
        arr.set(minIndex, temp);

        heapify(minIndex);
      }
    }

    // REMOVE (Min element)
    public int remove() {
      int data = arr.get(0);

      // step 1: swap first & last
      int temp = arr.get(0);
      arr.set(0, arr.get(arr.size() - 1));
      arr.set(arr.size() - 1, temp);

      // step 2: remove last
      arr.remove(arr.size() - 1);

      // step 3: heapify
      heapify(0);

      return data;
    }
    public boolean isEmpty() {
      return arr.size() == 0;
    }
  }

  public static void main(String args[]) {
    Heap h = new Heap();

    h.add(3);
    h.add(4);
    h.add(1);
    h.add(5);

    while (!h.isEmpty()) //heap sort time complexity is O(n log n) because we are removing n times and each time we are heapifying the array which takes log n time
    {
      System.out.println(h.getMin());
      h.remove();
    }
  }
}