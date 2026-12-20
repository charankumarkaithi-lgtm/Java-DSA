class Student{
    String name;
    int age;
    Student(String name,int age){
        this.name=name;
        this.age=age;
    }
    void show(){
        System.out.println("name:"+name);
        System.out.println("age:"+age);
    }
}
class Main{
    public static void main(String[] args){
        Student s1=new Student("charan",20);
        Student s2=new Student("chinni",24);
        s1.show();
        s2.show();
    }
}