class IncreasingNo{
  public static void main(String args[]){

    Inc i=new Inc();
    int n=1;
    i.Inc1(n);

  }
}
class Inc{
  int n;
  void Inc1(int n){
    if (n==10){
      System.out.println(n);
      return ;
    }
     System.out.println(n);
     Inc1(n+1);
  }
}