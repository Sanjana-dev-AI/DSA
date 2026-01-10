class First_occurance{
public static void main(String[] args) {
First f= new First();
int arr[]={1,2,3,4,3};
System.out.println(f.first1(arr,0,3));
}

}
class First{
  public int  first1(int []arr, int i,int key)
  {
    // base case

    if(arr.length==i)
    {
      return -1;
    }
    // recursive case
    if(key==arr[i])
    {
      return i;
    }
    //recursive call
    return first1(arr,i+1,key);
  }
}