 class Tilling_problem{
  public int tilling(int n)
  {
    // base case
    if(n==0 || n==1)
    {
      return 1;
    }
    // recursive case
    // vertical choice
    int fnm1= tilling(n-1);
    // horizontal choice
    int fnm2= tilling(n-2);
    
    return fnm1+fnm2;
  }
  public static void main(String args[]){
    Tilling_problem t=new Tilling_problem();
    int n=4;
    System.out.println(t.tilling(n));
  }

}