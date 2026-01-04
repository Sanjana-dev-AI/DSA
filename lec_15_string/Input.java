import java.util.*;
class Input{
  public static void main(String[]args){
    Scanner sc =new Scanner(System.in);//scanner object banaate hai
    System.out.print("enter your name:");
    String n=sc.next();// take input
    System.out.print("your name is:"+ n);//print words
    String n1=sc.nextLine();// take input
    System.out.print("your name is:"+ n1);//print whole line
  }
}