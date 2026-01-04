
/* 
static keyword: static keyword in java is used to share the same variable or methode of a given class.

inside the clase we can make the static 
like:
propertise 
functions
blocks
Nested classes

*/
public class Static_keyword {
    public static void main(String args[]) {

        Student s1 = new Student();     // FIX 1: declare s1 properly
        s1.school_name = "bnct";   // FIX 2: access static variable using class name

        Student s2 = new Student();
        System.out.println(s2.school_name); // prints bnct
    }
}

class Student {
    String name;
    int roll_no;
    static String school_name;

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }
}
