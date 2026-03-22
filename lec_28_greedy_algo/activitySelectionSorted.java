import java.util.*;

public class activitySelectionSorted {
  public static void main(String[] args) {

    int start[] = {1, 3, 0, 5, 8, 5};
    int end[] = {2, 4, 6, 7, 9, 9};

    // 2D array -> [index, start, end]
    int activities[][] = new int[start.length][3];

    for (int i = 0; i < start.length; i++) {
      activities[i][0] = i;        // activity number
      activities[i][1] = start[i]; // start time
      activities[i][2] = end[i];   // end time
    }

    // sort based on end time
    Arrays.sort(activities, Comparator.comparingInt(a -> a[2]));

    int maxAct = 0;
    ArrayList<Integer> ans = new ArrayList<>();

    // first activity
    maxAct = 1;
    ans.add(activities[0][0]);
    int lastEnd = activities[0][2];

    for (int i = 1; i < activities.length; i++) {
      if (activities[i][1] >= lastEnd) {
        maxAct++;
        ans.add(activities[i][0]);
        lastEnd = activities[i][2];
      }
    }

    // output
    System.out.println("Max activities = " + maxAct);
    for (int i = 0; i < ans.size(); i++) {
      System.out.print("A" + ans.get(i) + " ");
    }
  }
}