public class Hierarchial_inheritance{
    public static void main(String args[]) {
        Mammal f1 = new Mammal();
        f1.eat();      // parent class method
        f1.breath();   // parent class method    // child class method
        f1.Walk();
 
    }
}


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
class Brid extends Animal {
    void Bird() {
        System.out.println("brids");
    }
}
class Mammal extends Animal {
    void Walk() {
        System.out.println("mammal");
    }
}









