import java.util.*;
class Main{
    public static void main(String[] args){
        ArrayDeque<Integer> queue=new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);
        System.out.println("Queue:"+queue);

        System.out.println("Front:"+queue.peek());

        queue.poll();
        System.out.println("After deletion:"+queue);

        System.out.println("Size:"+queue.size());

        System.out.println("Is Empty:"+queue.isEmpty());

        System.out.println("searching:"+queue.contains(10));

    }
}