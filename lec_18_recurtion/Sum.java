 class Sum{
  public static void main(String[]args)
  {
    int n=50;
    Sum1 s=new Sum1();
    System.out.println(s.sum(n));

  }
 }
 class Sum1{
  int sum(int n)
  {
    if (n==0)
    {
      return 0;
    }
    return n+sum(n-1);
  }
 }