import java.util.*;
class Stack{
    public static void main(String[] args){
    ArrayDeque<Integer> stack=new ArrayDeque<>();
    stack.push(10);
    stack.push(20);
    stack.push(300);
    stack.push(40);
    stack.push(50);

    System.out.println(stack);
    System.out.println(stack.isEmpty());
    System.out.println(stack.getFirst());//returns top element
    System.out.println(stack.getLast());//returns last element
    System.out.println(stack.peek());//returns top element
    System.out.println();

    int max=stack.peek();
    for(int x:stack){
        if(x>=max){
            max=x;
        }
    }
    System.out.println("largest:"+max);

    int min=stack.peek();
    for(int x:stack){
        if(x<=min){
            min=x;
        }
    }
    System.out.println("smallest:"+min);

    int target=10;
    boolean found=false;
    for(int x:stack){
        if(x==target){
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