/*
super keyword:super keyword is used to refer immediate parent class object.

* to access parent''s'propertise
* to access parent's function
* to access parent's constructor

*/
class Super_keyword{
  public static void main(String args[]){
    Horse h1=new Horse();
    System.out.println(h1.color);

  }
}

class Animal{
  String color;
  Animal(){
    System.out.println("animal constructor is called");
  }
}
class Horse extends Animal{
  Horse(){
   
    super.color="red";
    System.out.println("horse constructor is called");
  }


}