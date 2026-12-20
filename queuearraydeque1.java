import java.util.*;//searching an elemnt
class Main{
    public static void main(String[] args){
        ArrayDeque<Integer> queue=new ArrayDeque<>();
        queue.offer(90);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);
        System.out.println("Queue:"+queue);

        int search=queue.peek();
        boolean found=false;
        for(int x:queue){
            if(x==search){
                found=true;
                break;
            }
        }
        if(found){
            System.out.println("element found");
        }else{
            System.out.println("not found");
        }
    }
}