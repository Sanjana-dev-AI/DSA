public class Rod_Cutting{
  public static int cutRod(int length[],int price[],  int totalLengthofrod) {
    int dp[][]=new int[length.length+1][totalLengthofrod+1];
    int n=length.length;
    for(int i=0;i<n+1;i++){
      dp[i][0]=0;
    }
    for(int j=0;j<totalLengthofrod+1;j++){
      dp[0][j]=0;
    }
    for(int i=1;i<n+1;i++){
      for(int j=1;j<totalLengthofrod+1;j++){
        if(length[i-1]<=j){
          dp[i][j]=Math.max(price[i-1]+dp[i][j-length[i-1]],dp[i-1][j]);
        }
        else{
          dp[i][j]=dp[i-1][j];
        }
      }
    }
    return dp[n][totalLengthofrod];
  }
  public static void main(String[] args) {
    int length[]={1,2,3,4,5,6,7,8};
    int price[]={1,5,8,9,10,17,17,20};
    int n=8;
    System.out.println(cutRod(length,price,n));
  }
}