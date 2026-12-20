import java.util.*;
class State{
    private int age;
    public void setAge(int age){
        if(age>0){
        this.age=age;
    }else{
        System.out.println("Inavlid age");
    }
    }
    public int getAge(){
        return age;
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age:");
        int n=sc.nextInt();
        State s=new State();
        s.setAge(n);
        System.out.println(s.getAge());
    }
}