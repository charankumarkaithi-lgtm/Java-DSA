import java.util.*;
class Main{
    public static void main(String[] args){
        ArrayDeque<Integer> queue=new ArrayDeque<>();
        ArrayDeque<Integer> stack=new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);
        queue.offer(60);
        queue.offer(70);
        queue.offer(80);
        queue.offer(90);
        queue.offer(100);
        System.out.println("Queue:"+queue);

        int k=6;
        for(int i=0;i<k;i++){
            stack.push(queue.poll());
        }
        System.out.println("Queue:"+queue);
        System.out.println("Stack:"+stack);
        while(!stack.isEmpty()){
            int x=stack.pop();
            queue.offer(x);
        }

        for(int i=0;i<queue.size()-k;i++){      //Imp part-removing the front elements and inserting the same elements at rear
            queue.offer(queue.poll());
        }

        System.out.println("reversed queue for k elements:"+queue);

    }
}