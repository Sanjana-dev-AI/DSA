// Abstraction: hiding all the unnnecessary details and showing only the important parts to the user


/*  Abstract class

1. can not create an instence of abstract class
2.can have a - abstract methods and non abstrct method
3.can have constractor



*/
public class Abstraction{
  public static void main(String args[]){
/*Horse h1=new Horse();
h1.eat();
h1.walk();
//System.out.println(h1.color);
*/
Got g1=new Got();

  }
}
 abstract class Animal{
  String color;
 
  Animal(){
    System.out.println("animal constractor is called");
  }
  void eat(){
    System.out.println("eating grass");
  }
  abstract void walk();

}
 class Horse extends Animal{
  Horse(){
    System.out.println("horse constructor is called ");
  }
  void changeColor(){
    color="black";
  }
  void walk(){
   System.out.println("it have 4 legs");
  }

}

class Got extends Horse{
  Got(){
    System.out.println("got constructor is called");
  }
}
 class Chicken extends Animal{
  void changeColor(){
    color="red";
  }
  void walk(){
    System.out.println("it have 2 legs");
  }
}