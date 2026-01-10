class Feb{
  public static void main(String args[])
  {
   Feb1 f=new Feb1();
   int n=5;
   f.feb2(n);
  }

}
class Feb1{
    int f=0; 
    int f1=1;
  void feb2(int n){  
    if(n==0)
    {
     return;
    }
    System.out.println(f);
    int temp=f+f1;
    f=f1;
    f1=temp;
    feb2(n-1);

  }
}