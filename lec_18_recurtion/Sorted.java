class Sorted{
  public static void main(String[]args){
 
    int arr[]={1,2,3,9,5,6};
    sort s=new sort();
    
    System.out.println((s.sort1(arr,0)));
  }
}
class sort{
   boolean sort1( int []arr,int i){
    if(i==arr.length-1){
      return true;
    }
    if(arr[i]>arr[i+1]){
      return false;
    }
    {
      return sort1(arr,i+1);
    }

  }
}