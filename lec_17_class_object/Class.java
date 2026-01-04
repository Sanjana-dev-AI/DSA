public class Class{
  public static void main(String args[]){
    //pen
    Pen p1=new Pen();
    p1.setColor("bule");
    System.out.println(p1.color);
    p1.setTip(5);
    System.out.println(p1.tip);
   //student
    Student s1=new Student();
    s1.marks(40,40);
    System.out.println(s1.marks);
    //bankaccount
    Bank b1=new Bank();
    b1.username="sanjana";
    System.out.println(b1.username);
    b1.setpassword("123wertsdfg");





  }
}

//class1
class Pen{
  //property+function
  String color;
  int tip;
  void setColor(String newColor){
    color=newColor;
  }
  void setTip(int newTip){
    tip=newTip;
  }

}

//class2
class Student{
  //property+function
  String name;
  int age;
  float marks;
  void marks(int phy,int math){
    marks=(phy+math)/2;

  }

}

// class3
class Bank{
  public String username;
  private String password;
  public void setpassword(String pwd){
    password=pwd;
  }
  

}