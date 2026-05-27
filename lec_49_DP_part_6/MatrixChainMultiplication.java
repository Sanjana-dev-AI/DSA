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


  }
}