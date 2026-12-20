import java.util.*;     //Kth smallest Element
class Main{
    public static void main(String[] args){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        PriorityQueue<Integer> pq1=new PriorityQueue<>(Collections.reverseOrder());
        pq.offer(10);
        pq.offer(20);
        pq.offer(30);
        pq.offer(40);
        pq.offer(50);
        pq.offer(60);
        pq.offer(70);
        pq.offer(80);
         int k=6;
         for(int i=0;i<k;i++){
            pq1.offer(pq.poll());
         }

         System.out.println("Kth smallest element:"+pq1.peek());
    }
}