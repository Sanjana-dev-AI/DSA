import java.util.HashMap;
public class LargestSumArrWithSumZero{
  public static void main(String args[]){
    int arr[]={15,-2,2,-8,1,7,10,23};
    HashMap<Integer,Integer> map=new HashMap<>();
    // (sum,index)
    int sum=0;
    int maxLen=0;
    for(int i=0;i<arr.length;i++){
      sum+=arr[i];
      if(map.containsKey(sum)){
        maxLen=Math.max(maxLen,i-map.get(sum));
      }
      
      else{
        map.put(sum,i);
      }
  }
  System.out.println("Largest length of subarray with sum zero is " + maxLen);
}
}