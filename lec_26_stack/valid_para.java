import java.util.*;
public class valid_para{
public static boolean isValid(String str){
  Stack<Character> s=new Stack<>();
  for(int i=0;i<str.length();i++){
    char ch=str.charAt(i);
    // opening bracket
    if(ch=='(' || ch=='{' || ch=='['){
      s.push(ch);
    }else{
      //closing bracket
      if(s.isEmpty()){
        return false;
      }
      char top=s.peek();
      if((ch==')' && top=='(') || (ch=='}' && top=='{') || (ch==']' && top=='[')){
        s.pop();
      }else{
        return false;
      }
    }
  }
  return s.isEmpty();

}



  public static void main(String args[]){
    String str="({})[]";// it is return true
    System.out.println(isValid(str));

  }
}