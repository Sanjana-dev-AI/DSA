 
   public class Fact{
    public static void main(String args[]){
      int n=5;
      Fac f =new Fac();
      System.out.println(f.fact(n));



    }

  } 
  class Fac{
    int fact(int n){
      if(n==0)
      {
        return 1;
      }
      
      return n*fact((n-1));
    }
   
  }