class Que4{
  public static void main(String args[]){
    Vehicle v= new Car();
    v.print();// due to overriding print car Derive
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
  void print(){
    System.out.println("derive class(car)");
  }
}