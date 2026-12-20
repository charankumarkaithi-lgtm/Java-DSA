class Student{
    String name;
    int age;
    void show(){
        System.out.println("name:"+name);
        System.out.println("age:"+age);
    }
}
class Main{
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student();
        s1.name="charan";
        s2.name="chinni";
        s1.age=20;
        s2.age=24;
        s1.show();
        s2.show();
    }
}