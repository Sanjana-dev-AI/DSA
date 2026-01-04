/*
compile time polymorphism it is also known as  static
1.method overloading


runtime polymorphism
1.method overriding
*/



/* METHODE OVERLOADING




public class Polymorphism{
  public static void main( String args[]){
  Calculator c1=new Calculator();
//  System.out.println(c1.sum(10,20));OR
int sum1=c1.sum(19,1,1);
System.out.println("sum is"+sum1);

  }
}
class Calculator{
  int sum(int a,int b){
    return a+b;
  }
    int sum(int a,int b ,int c){
    return a+b+c;
  }
}


*/


//METHODE OVERRIDING
public class Polymorphism{
  public static void main(String args[]){
    Deer d1=new Deer();
    d1.eat();
  }
}
class Animal{
  void eat(){
    System.out.println("eating anythig");
  }
}

class Deer extends Animal{
  void eat(){
    System.out.println("eating grass");
  }
}