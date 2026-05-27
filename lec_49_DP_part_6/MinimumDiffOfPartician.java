public class MinimumDiffOfPartician{
  //O(n*sum) time and space complexity
  public static int minDiff(int arr[]){
    int n=arr.length;
    int sum=0;
    for(int i=0;i<n;i++){
      sum+=arr[i];
    }
    int W=sum/2;
    int dp[][]=new int[n+1][sum/2+1];
    // initialization
    for(int i=0;i<n+1;i++){
      for(int j=0;j<W+1;j++){
        if(i==0||j==0){
          dp[i][j]=0;
        }
      }
    }
    // bottom-up approach
    for(int i=1;i<n+1;i++){
      for(int j=1;j<W+1;j++){
        if(arr[i-1]<=j){// include the element
          dp[i][j]=Math.max(dp[i-1][j],dp[i-1][j-arr[i-1]]+arr[i-1]);
        }
        else{// exclude the element
          dp[i][j]=dp[i-1][j];
        }
      }
    }
int sum1=dp[n][W];
    int sum2=sum-sum1;
    return Math.abs(sum1-sum2);

  }
  public static void main(String args[]){
    int arr[]={1,6,11,5};
    System.out.println(minDiff(arr));
  }
}