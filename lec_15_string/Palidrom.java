class Palidrom{
  public static void main(String[] args)
  {
    int n=1234;
    int i;
    int rev=0;
    int sum = n;
    int last_d;
    while(n>0)
    {
      last_d=n%10;
      rev=rev*10+last_d;
      n=n/10;
    }
      System.out.println(rev);
    if(sum==rev){
      System.out.print("palidrom");
    }
    else{
      System.out.print("not palidrom");
    }
}}