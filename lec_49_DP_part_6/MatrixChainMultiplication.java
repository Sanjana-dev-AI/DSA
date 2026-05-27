public class MatrixChainMultiplication{
  public static int mcmRec(int arr[],int i,int j){
    if(i==j){
      return 0;// single matrix  case
    }
    int ans=Integer.MAX_VALUE;// initialization with positive integer value
    for(int k=i;k<j;k++){
      int cost1=mcmRec(arr,i,k);
      int cost2=mcmRec(arr,k+1,j);
      int cost3=arr[i-1]*arr[k]*arr[j];
      int finalCost=cost1+cost2+cost3;
      ans=Math.min(ans,finalCost);
      
    }
    return ans;// minimum cost of multiplication of matrix from i to j
  }








  public static int mcmMem(int arr[],int i,int j,int dp[][]){
    if(i==j){
      return 0;// single matrix  case
    }
    if(dp[i][j]!=-1){
      return dp[i][j];
    }
    int ans=Integer.MAX_VALUE;// initialization with positive integer value
    for(int k=i;k<j;k++){
      int cost1=mcmMem(arr,i,k,dp);
      int cost2=mcmMem(arr,k+1,j,dp);
      int cost3=arr[i-1]*arr[k]*arr[j];
      int finalCost=cost1+cost2+cost3;
      ans=Math.min(ans,finalCost);
      
    }
    return dp[i][j]=ans;// minimum cost of multiplication of matrix from i to j
  }



public static int mcmTabu(int arr[],int n){
  int dp[][]=new int[n][n];
  for(int i=0;i<n;i++){
    dp[i][i]=0;// single matrix case
  }
  for(int len=2;len<n;len++){
    for(int i=1;i<=n-len;i++){
      int j=i+len-1;
      dp[i][j]=Integer.MAX_VALUE;
      for(int k=i;k<j;k++){
        int cost1=dp[i][k];
        int cost2=dp[k+1][j];
        int cost3=arr[i-1]*arr[k]*arr[j];
        int finalCost=cost1+cost2+cost3;
        dp[i][j]=Math.min(dp[i][j],finalCost);
      }
    }
  }
  printMatrix(dp);
  return dp[1][n-1];
}
public static void printMatrix(int dp[][]){
  for(int i=0;i<dp.length;i++){
    for(int j=0;j<dp[0].length;j++){
      System.out.print(dp[i][j]+" ");
    }
    System.out.println();
  }}
  



  public static void main(String[] args){
    int arr[]={1,2,3,4,3};//n=5
    int n=arr.length;
    System.out.println(mcmRec(arr,1,n-1));
    int dp[][]=new int[n][n];
    for(int i=0;i<n;i++){
      for(int j=0;j<n;j++){
        dp[i][j]=-1;
      }
    }
    System.out.println(mcmMem(arr,1,n-1,dp));
    System.out.println(mcmTabu(arr,n));


  }
}