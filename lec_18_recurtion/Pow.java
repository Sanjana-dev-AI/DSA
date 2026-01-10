class Pow{
  public static void main(String args[]){
    Pow1 p=new Pow1();
    int x=10;
    System.out.println(p.pow2(2,x));
      }
 
}
class Pow1{
 /* int pow2(int n,int x)
  {
    if (x==0)
    {
      return 1;
    }
    return n*( pow2(2,x-1));
  }
}
*/

//second approach
int pow2(int n, int x)
{
    if (x == 0)
    {
        return 1;
    }

    int half = pow2(n, x / 2);

    if (x % 2 == 0)
    {
        return half * half;
    }
    else
    {
        return n * half * half;
    }
}

}