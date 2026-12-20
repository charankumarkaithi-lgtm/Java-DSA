import java.util.*;     //copieng one stack into another stacks
class Main{
    public static void main(String[] args){
        ArrayDeque<Integer> stack1=new ArrayDeque<>();
        ArrayDeque<Integer> temp=new ArrayDeque<>();
        ArrayDeque<Integer> stack2=new ArrayDeque<>();
        stack1.push(7);
        stack1.push(52);
        stack1.push(74);
        stack1.push(17);
        System.out.println(stack1);

        while(!stack1.isEmpty()){
            temp.push(stack1.pop());
        }
        System.out.println("Old stack:"+stack1);    //after coping , elements are removed from old stack
        
        while(!temp.isEmpty()){
            int x=temp.pop();
            stack1.push(x);
            stack2.push(x);
        }
        
        System.out.println("Copied stack:"+stack2);
        System.out.println("Old stack:"+stack1);



    }
}