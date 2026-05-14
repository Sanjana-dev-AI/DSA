public class Fib {//O(n) time complexity and O(n) space complexity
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
  public static void main(String args[]){
    int n=6;
    int f[]=new int[n+1];//n+1 because we want to store value of n at index 0 to n
    System.out.println(fib(n,f));
  }
}
