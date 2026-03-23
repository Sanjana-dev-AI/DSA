import java.util.*;

public class JobSequencingProblem {

  static class Job {
    int deadline;
    int profit;
    int id; // 0(A),1(B),2(C)

    public Job(int i, int d, int p) {
      id = i;
      deadline = d;
      profit = p;
    }
  }

  public static void main(String args[]) {

    int jobInfo[][] = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};

    Job jobs[] = new Job[jobInfo.length];

    // create jobs
    for (int i = 0; i < jobInfo.length; i++) {
      jobs[i] = new Job(i, jobInfo[i][0], jobInfo[i][1]);
    }

    // sort jobs based on profit (descending)
    Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

    int result[] = new int[jobs.length];
    Arrays.fill(result, -1);

    // job sequencing logic
    for (int i = 0; i < jobs.length; i++) {
      for (int j = Math.min(jobs.length, jobs[i].deadline) - 1; j >= 0; j--) {
        if (result[j] == -1) {
          result[j] = jobs[i].id;
          break;
        }
      }
    }

    // print result
    System.out.println("Selected Jobs:");
    for (int i = 0; i < result.length; i++) {
      if (result[i] != -1) {
        System.out.print("J" + result[i] + " ");
      }
    }
  }
}