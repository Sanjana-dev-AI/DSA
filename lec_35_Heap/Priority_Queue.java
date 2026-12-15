import java.util.Comparator;
import java.util.PriorityQueue;
class Priority_Queue{
  public static void main(String args[]){
   PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());
   pq.add(4);
   pq.add(2);
   pq.add(1);
   pq.add(3);
   while(!pq.isEmpty()){
     System.out.println(pq.peek());
     pq.remove();
   }

  }
}