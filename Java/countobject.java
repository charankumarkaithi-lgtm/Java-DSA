class Student{
    static int count=0;
    Student(){
        count++;
    }
}
class Main{
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();
        Student s4=new Student();
        Student s5=new Student();
        System.out.println(Student.count);
        
    }
}