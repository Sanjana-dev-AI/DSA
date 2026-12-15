class Que5{
  public static void main(String args[]){
    Car v= new Car();
    v.print1();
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