public class Multilevel_inheritance {
    public static void main(String args[]) {

        Dog d1= new Dog();
        d1.eat();
        d1.legs=4;
        System.out.println(d1.legs);

    }
}

//SINGLE LEVEL INHERITANCE


// base class or parent class
class Animal {
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breath() {
        System.out.println("breath");
    }
}


class Mammal extends Animal{
  int legs;
}
class Dog extends Mammal{
String breed;
}








