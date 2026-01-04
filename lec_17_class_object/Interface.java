// interface is the blueprint of the class
/* class: blueprint of the object
interface:blueprint of the class and it is impliment the  multiple inheritance
and also achive total abstructor
 


 PRORERTISE OF INTERFARENCE:
 1.All methode are public abstact & without implimentation
 2. used to achive total abstructor
 3.variable in the interface final public and static

*/
public class Interface{
  public static void main(String args[]){
    Queen q1=new  Queen();
    q1.move();

  }
}
 interface chaceplayer{
  void move();
 }

 class Queen implements chaceplayer{
     public void move(){
   System.out.println("queen move left, right,up,down,diagon(in all direction)");
   }
}

 class king implements chaceplayer{
   public void move(){
   System.out.println("queen move left, right,up,down,diagon(in one step)");
   }
}
 class Rook implements chaceplayer{
   public void move()
   {
    System.out.println("queen move left, right,up,down");
   }
}

