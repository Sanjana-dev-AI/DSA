// stock span problem
import java.util.*;
class que4{
  public static void stockSpan(int stockes[],int span[]){
    Stack<Integer> s=new Stack<>();
    span[0]=1;
    s.push(0);
    for(int i=1;i<stockes.length;i++){
      while(!s.isEmpty() && stockes[s.peek()]<=stockes[i]){
        s.pop();
      }
      if(s.isEmpty()){
        span[i]=i+1;
      }else{
        span[i]=i-s.peek();
      }
      s.push(i);
    }
  }
  public static void main(String args[]){
    int stockes[]={100,80,60,70,60,75,85};
    int span[]=new int [stockes.length];
    stockSpan(stockes,span);
    System.out.println("stock span is:");
    for(int i=0;i<stockes.length;i++){
      System.out.println(span[i]+"");
    }
  }
}