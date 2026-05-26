import java.util.*;

public class Catalans{
  public static int catalansRecc(int n){
    if(n==0 || n==1){
      return 1;
    }
    int result=0;
    for(int i=0;i<n;i++){
      result+=catalansRecc(i)*catalansRecc(n-i-1);
    }
    return result;
  }
  public static int catalansMemo(int n,int dp[]){
    if(n==0 || n==1){
      return 1;
    }
    if(dp[n]!=-1){
      return dp[n];
    }
    int result=0;
    for(int i=0;i<n;i++){
      result+=catalansMemo(i,dp)*catalansMemo(n-i-1,dp);
    }
    return dp[n]=result;
  }
  public static int catalansTabu(int n){
    int dp[]=new int[n+1];
    dp[0]=1;
    dp[1]=1;
    for(int i=2;i<=n;i++){
      for(int j=0;j<i;j++){
        dp[i]+=dp[j]*dp[i-j-1];
      }
    }
    return dp[n];
  }

  public static void main(String[] args){
    int n=3;
    System.out.println(catalansRecc(n));
    int dp[]=new int[n+1];
    Arrays.fill(dp,-1);
    System.out.println(catalansMemo(n,dp));
    System.out.println(catalansTabu(n));
  }
}