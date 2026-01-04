/* 


get:to return the value
set: to modify the value
THIS:this keyword is used to refers to the curret obj

 */


public class Setter{
  public static void main(String args[]){
    //pen
    Pen p1=new Pen();
    p1.setColor("bule");
    System.out.println(p1.getColor());
    p1.setTip(5);
    System.out.println(p1.gettip());
 





  }
}

//class1
class Pen{
  //property+function
  private String color;
  private int tip;
  //geteer
  String getColor(){
    return this.color;
  }
  int gettip(){
    return this.tip;
  }
  //setter
  void setColor(String newColor){
    this.color=newColor;
  }
  void setTip(int newTip){
    this.tip=newTip;
  }

}