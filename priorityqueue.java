import java.util.*;
class Main{
    public static void main(String[] args){
        PriorityQueue<Integer> pq=new PriorityQueue<>();  //By default it followa Min-Heap=smallest element has highest priority,it will be removed first
        //PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());  //Max-Heap=sometimes we need the largest element remove first
        pq.offer(60);
        pq.offer(90);
        pq.offer(30);
        pq.offer(40);
        pq.offer(50);
        System.out.println(pq);

        System.out.println("Peek:"+pq.peek());  //higehest priority

        System.out.println("Poll:"+pq.poll());

        System.out.println("After deletion:"+pq);

    }
}