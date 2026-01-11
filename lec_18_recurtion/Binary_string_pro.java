 class Binary_string_pro{
  public static void main(String args[]){
    Str1 s=new Str1();
    s.binary(3,0,new String(""));
  }

}
class Str1{
  void binary(int n, int lastPlace, String str){
    // base case
    if(n==0)
    {
      System.out.println(str);
      return;
    }
//kaam
     binary(n-1,0,str+"0");
     if(lastPlace==0)
     {
       binary(n-1,1,str+"1");
     }

  }
}