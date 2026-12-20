class Person{
    String name;
    public Person(String name){
        this.name=name;
    }
}
class Student extends Person{
    int marks;
    public Student(String name,int marks){
        super(name);
        this.marks=marks;
    }
    public void display(){
        System.out.println("Name:"+name);
        System.out.println("Marks:"+marks);
    }
}
class Main{
    public static void main(String[] args){
        Student s=new Student("charan",90);
        s.display();
    }
}