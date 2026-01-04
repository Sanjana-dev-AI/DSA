/*
❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️
Java Constructor – Definition & Rules
❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️
🔹 Constructor kya hota hai? (Definition)
Java me constructor ek special method hota hai jo object create hote hi automatically call ho jata hai.
Iska main kaam hota hai object ke data members ko initialize (initial value dena).




❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️
Constructor ki Properties (Java)
❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️❤️

🔹 Constructor ki main properties (points me)

1️⃣ Class ke naam jaisa hota hai
Constructor ka naam exact class name ke same hota hai.

2️⃣ Koi return type nahi hota
Na void, na koi aur datatype.

3️⃣ Automatically call hota hai
Jab bhi new keyword se object banta hai, constructor khud call ho jata hai.

4️⃣ Object initialization ke liye use hota hai
Variables ko starting value dene ka kaam karta hai.

5️⃣ Overloading allowed hai
Ek class me multiple constructors ho sakte hain (different parameters ke saath).

6️⃣ Inheritance me directly inherit nahi hota
Parent class ka constructor child class me directly inherit nahi hota.

7️⃣ Static nahi ho sakta
Constructor ko static declare karna allowed nahi hai.

8️⃣ Access modifiers allowed hote hain
Constructor public, private, protected, ya default ho sakta hai.

9️⃣ Default constructor Java khud deta hai
Agar programmer constructor na banaye, Java automatically default constructor bana deta hai.

🔟 Constructor method jaisa dikhta hai but method nahi hota
Kyuki iska naam class ke same hota hai aur return type nahi hota.
 */



public class Constructors{
  public static void main(String args[]){
    Student1 s2= new Student1();

   Student s1= new Student("sanjna");
    System.out.println(s1.name);

  }
}


//class 1
class Student1{
  String name;
  int roll;

  // non parameterized constructor
  Student1(){
 System.out.println("constructors is called ...");
  }
}


//class 2
class Student{
  String name;
  int roll;

  // parameterized constructor
  Student(String name){
  this.name=name;
  }
}

