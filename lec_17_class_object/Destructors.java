// in java we can not write the destructor  for delet the object bc  in java occurs garbage collector automatic delete the object if that object are not in use

public class Destructors {
    public static void main(String args[]) {

        Student s1 = new Student();
        s1.name = "san";
        s1.roll = 123;
        s1.password = "abcd";
        s1.marks[0] = 100;
        s1.marks[1] = 200;
        s1.marks[2] = 300;

        Student s2 = new Student(s1);   // deep copy
        s2.password = "xyz";
        s1.marks[2] = 30000000;

        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);
        }

        // user-defined destructor call
        s1.destroy();
        s2.destroy();
    }
}

class Student {
    String name;
    int roll;
    String password;
    int marks[];

    // deep copy constructor
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = s1.marks[i];
        }
    }

    Student() {
        marks = new int[3];
        System.out.println("constructor is called ...");
    }

    // user-defined destructor (own)
    void destroy() {
        name = null;
        password = null;
        marks = null;
        System.out.println("Resources released by user-defined destructor");
    }
}
