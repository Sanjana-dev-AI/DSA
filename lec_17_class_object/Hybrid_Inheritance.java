public class Hybrid_Inheritance {
    public static void main(String args[]) {

        Dog d1 = new Dog();
        d1.eat();     // Animal
        d1.walk();    // Mammal
        d1.bark();    // Dog

        Cat c1 = new Cat();
        c1.eat();     // Animal
        c1.walk();    // Mammal
        c1.meow();    // Cat
    }
}

// base class
class Animal {
    void eat() {
        System.out.println("animal eats");
    }
}

// intermediate class (multilevel)
class Mammal extends Animal {
    void walk() {
        System.out.println("mammal walks");
    }
}

// hierarchical inheritance
class Dog extends Mammal {
    void bark() {
        System.out.println("dog barks");
    }
}

class Cat extends Mammal {
    void meow() {
        System.out.println("cat meows");
    }
}
