class Str_fun_com{
 static String index(String str,int st,int ed)
  {
   String str1="";
   for(int i=st;i<ed-1;i++)
   {
     str1= str1+str.charAt(i);
   }
   return str1;

  }
  public static void main(String[]args){
    String str="sanjana gupta";
    System.out.print(index(str,3,5));

  }
  
}