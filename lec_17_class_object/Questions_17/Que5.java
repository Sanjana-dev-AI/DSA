class Que5{
  public static void main(String args[]){
    Vehicle v= new Car();
    v.print1();// it have not  print1 it have only print funtion
    Vehicle v1 =new Vehicle();
    v1.print();

  }
  
}
class Vehicle{
  void print(){
    System.out.println("base class (vehicle)");
  }
}
class Car extends Vehicle{
  void print1(){
    System.out.println("derive class(car)");
  }
}