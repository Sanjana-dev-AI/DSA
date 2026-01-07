class Que9{
  public static void main(String args[]){
    Test t= new Test();
    t.changeB();
    System.out.println(Test.a+Test.b);

  }
}
class Test{
  static int a=10;
  static int b;
  static void  changeB(){
     b=a*3;
     System.out.println(b);// with this line output is:30 and 40 and without this  line output is 40;
  }
}