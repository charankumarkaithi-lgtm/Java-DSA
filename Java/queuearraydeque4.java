import java.util.*;     //Dividing a queue into 2 equal halves and alternatively combining their elements
class Main{                 //ODD numbers as total numbers problem
    public static void main(String[] args){
        ArrayDeque<Integer> q1=new ArrayDeque<>();
        ArrayDeque<Integer> q2=new ArrayDeque<>();
        ArrayDeque<Integer> q3=new ArrayDeque<>();
        q1.offer(10);
        q1.offer(20);
        q1.offer(30);
        q1.offer(40);
        q1.offer(50);
        q1.offer(60);
        q1.offer(70);

        int k=q1.size()/2;
        for(int i=0;i<k;i++){
            q2.offer(q1.poll());
        }

        System.out.println("First half:"+q2);
        System.out.println("Second half:"+q1);

        while(!q2.isEmpty()){
            q3.offer(q2.poll());
            while(!q1.isEmpty()){
                q3.offer(q1.poll());
                break;
            }
        }
        while(!q1.isEmpty()){
            q3.offer(q1.poll());
        }

        System.out.println("output:"+q3);
    }
}