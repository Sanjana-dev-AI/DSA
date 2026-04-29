import java.util.*;
public class SubArrSumEqu2k {
  public static void main(String args[]){
    int arr[]={10,5,2,7,1,9};
    int k=15;
    HashMap<Integer,Integer> map=new HashMap<>();
    // (sum,index)
    int sum=0;
    int ans=0;
    for(int i=0;i<arr.length;i++){//O(n)
      sum+=arr[i];// sum of subarray (j)
      if(map.containsKey(sum-k)){
        ans=map.get(sum-k);
      }
      map.put(sum,map.getOrDefault(sum,0)+1);
  }
  System.out.println("Largest length of subarray with sum zero is " + ans);
}
}