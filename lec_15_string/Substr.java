class Substr{


public static String sub(String str,int a,int b){
  String substr ="";
  for( int i=a;i< b;i++ )
  {
    substr=substr+ str.charAt(i);
  }
  return substr;
}
public static void main (String[] args){
  String str="sanjana";
  System.out.print(sub(str,0,5));
  // System.out.println(str.substr(0,5));
}
}
