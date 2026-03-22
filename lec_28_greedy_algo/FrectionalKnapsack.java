import java.util.Arrays;
import java.util.Comparator;

public class FrectionalKnapsack {
  public static void main(String args[]) {
    int val[] = {60, 100, 120};
    int weight[] = {10, 20, 30};
    int w = 50;

    double ratio[][] = new double[val.length][2];

    // 0th col => index, 1st col => ratio
    for (int i = 0; i < val.length; i++) {
      ratio[i][0] = i;
      ratio[i][1] = (double) val[i] / weight[i];
    }

    // ascending order
    Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

    int capacity = w;
    double finalVal = 0;

    for (int i = ratio.length - 1; i >= 0 && capacity > 0; i--) {
      int idx = (int) ratio[i][0];

      if (capacity >= weight[idx]) {
        finalVal += val[idx];
        capacity -= weight[idx];
      } else {
        // fractional part
        finalVal += (ratio[i][1] * capacity);
        capacity = 0;
      }
    }

    System.out.println("Final Value = " + finalVal);
  }
}