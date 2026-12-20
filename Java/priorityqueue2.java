import java.util.*;     //Kth largest Element
class Main{
    public static void main(String[] args){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        PriorityQueue<Integer> pq1=new PriorityQueue<>(Collections.reverseOrder());
        pq1.offer(10);
        pq1.offer(20);
        pq1.offer(30);
        pq1.offer(40);
        pq1.offer(50);
        pq1.offer(60);
        
        int k=4;
        for(int i=0;i<k;i++){
            pq.offer(pq1.poll());
        }

        System.out.println("Kth largest element:"+pq.peek());
    }
}