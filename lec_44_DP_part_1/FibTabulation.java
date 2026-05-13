public class FibTabulation{//O(n) time complexity and O(n) space complexity
  public static  int fib(int n,int f[]){
    if(n==0||n==1){
      return n;
    }
    if(f[n]!=0){
      return f[n];
    }
    f[n] =fib(n-1,f)+fib(n-2,f);
    return f[n];
  }
  public static int findTebalution(int n){
    int dp[]=new int[n+1];
    dp[0]=0;
    dp[1]=1;
    for(int i=2;i<=n;i++){
      dp[i]=dp[i-1]+dp[i-2];
    }
    return dp[n];
  }
  public static void main(String args[]){
    int n=6;
    int f[]=new int[n+1];//n+1 because we want to store value of n at index 0 to n
    System.out.println(fib(n,f));
    System.out.println("");
   System.out.println (findTebalution(n));
  }
}
