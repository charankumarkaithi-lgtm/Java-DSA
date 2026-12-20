import java.util.*;//reversed queue
class Main{
    public static void main(String[] args){
        ArrayDeque<Integer> queue=new ArrayDeque<>();
        ArrayDeque<Integer> stack=new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);
        System.out.println("Queue:"+queue);

        while(!queue.isEmpty()){
            stack.push(queue.poll());
        }

        //System.out.println("Stack elements:"+stack);

        while(!stack.isEmpty()){
            int x=stack.pop();
            queue.offer(x);
        }

        System.out.println("Reversed queue:"+queue);
    }
}