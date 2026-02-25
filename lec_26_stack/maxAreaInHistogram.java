import java.util.Stack;
class maxAreaInHistogram{
public static void maxArea(int arr[]){
 
 int maxArea=0;
 int nsr[]=new int[arr.length];
 int nsl[]=new int[arr.length];
 Stack<Integer> s=new Stack<>();
  //next Smaller Right
  for(int i=arr.length-1; i>=0;i--){
    while(!s.isEmpty()&& arr[s.peek()]>=arr[i]){
      s.pop();
    }
    if(s.isEmpty()){
      nsr[i]=arr.length;
    }

    else{
      nsr[i]=s.peek();
    }
    s.push(i);

  }


  // next Smallle left
  s=new Stack<>();// clear stack
  for(int i=0; i<arr.length;i++){
    while(!s.isEmpty()&& arr[s.peek()]>=arr[i]){
      s.pop();
    }
    if(s.isEmpty()){
      nsl[i]=-1;
    }

    else{
      nsl[i]=s.peek();
    }
    s.push(i);

  }



  // current area: width=j-i-1=nsr[i]-nsl[i]-1
  for(int i=0;i<arr.length;i++){
    int width=nsr[i]-nsl[i]-1;
    int height=arr[i];
    int area=height*width;
    maxArea=Math.max(area, maxArea);
  }
  System.out.println("Max Area in Histogram is: "+maxArea);



}

 public static void main(String args[]){
 int arr[]={2,1,5,6,2,3};//hights in histogram
 maxArea(arr);
 }
}