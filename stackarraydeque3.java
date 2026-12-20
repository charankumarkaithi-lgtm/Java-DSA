import java.util.*;     //removing all even elements from stack
class Main{
    public static void main(String[] args){
        ArrayDeque<Integer> stack=new ArrayDeque<>();
        ArrayDeque<Integer> temp=new ArrayDeque<>();
        stack.push(7);
        stack.push(52);
        stack.push(74);
        stack.push(17);
        System.out.println(stack);

        for(int x:stack){
            if(x%2!=0){
                temp.push(x);
            }
        }
        System.out.println("Odd elements:"+temp);
    }
}