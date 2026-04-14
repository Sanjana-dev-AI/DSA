import java.util.PriorityQueue;
class Priority_Queue{
  public static void main(String args[]){
   PriorityQueue<Integer> pq=new PriorityQueue<>(comparator.reverseOrder());// comparator.reverseOrder() it is used for reverse the logic and comparator is used for compare the items 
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