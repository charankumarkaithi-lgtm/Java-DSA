import java.util.*;
class Stack{
    static ArrayList<Integer> list=new ArrayList<>();
    public static void push(int data){
        list.add(data);
    }
    public static void pop(){
        if(list.isEmpty()){
            System.out.println("Stack is empty");
            return;
        }
        int top=list.size()-1;
        list.remove(top);
    }
    public static int peek(){
        if(list.isEmpty()){
            System.out.println("stack is empty");
            return -1;
        }
        int top=list.size()-1;
        return list.get(top);
    }
    public static boolean isEmpty(){
        return list.isEmpty();
    }
    public static int size(){
        return list.size();
    }
    public static void main(String[] args){
        push(10);
        push(20);
        push(30);
        push(40);
        System.out.println(list);
        pop();
        System.out.println(list);
        System.out.println(peek());
        System.out.println(size());
        System.out.println(isEmpty());

    }
}
