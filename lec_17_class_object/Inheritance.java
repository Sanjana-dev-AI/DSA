public class Inheritance {
    public static void main(String args[]) {
        Fish f1 = new Fish();
        f1.eat();      // parent class method
        f1.breath();   // parent class method
        f1.swim();     // child class method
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


// derived class or child class
class Fish extends Animal {
    int fins;

    void swim() {
        System.out.println("swims in water");
    }
}









