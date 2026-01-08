 
   public class Fact{
    public static void main(String args[]){
      int n=5;
      Fac f =new Fac();
      System.out.println(f.fun(n));



    }

  } 
  class Fac{
    int fun(int n){
      if(n==0)
      {
        return 1;
      }
      
      return n*fun((n-1));
    }
   
  }