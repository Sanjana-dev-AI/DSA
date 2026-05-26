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
  public static void main(String[] args){
    int n=4;
    System.out.println(catalansRecc(n));
  }
}