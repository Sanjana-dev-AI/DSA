class Permutation{
  public static void findPermutation(String str,String ans){
    // base condition
    if(str.length()==0){
      System.out.println(ans);
      return;
    }
    //recursion
    for(int i=0;i<str.length();i++){
      char curr=str.charAt(i);
      String ros=str.substring(0,i)+str.substring(i+1);
      findPermutation(ros,ans+curr);
    }
  }
  public static void main(String args[]){
    String a="abc";
    findPermutation(a,"");

  }

}