import java.util.*;
abstract class Student{
    String name;
    int marks;
    public Student(String name,int marks){
        this.name=name;
        this.marks=marks;
    }
    abstract public void grade();
    public void details(){
        System.out.println(name+" "+marks);
    }
}
class Calc extends Student{
    public Calc(String name,int marks){
        super(name,marks);
    }
    public void grade(){
        if(marks>=90){
            System.out.println("Grade-A");
        }else if(marks>=75 && marks<=89){
            System.out.println("Grade-B");
        }else if(marks>=60 && marks<=74){
            System.out.println("Grade-C");
        }else if(marks<=60){
            System.out.println("Grade-D");
        }else{
            System.out.println("Fail...");
        }
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter name:");
        String n=sc.nextLine();
        System.out.print("Enter marks:");
        int a=sc.nextInt();
        Calc c=new Calc(n,a);
        c.details();
        c.grade();
    }
}