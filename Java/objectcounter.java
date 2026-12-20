class Employee{
    String name;
    static int count=0;
    Employee(String name){
        this.name=name;
        count++;
    }
}
class Main{
    public static void main(String[] args){
        Employee e1=new Employee("A");
        Employee e2=new Employee("B");
        Employee e3=new Employee("C");
        Employee e4=new Employee("D");
        System.out.println("Total Employess:"+Employee.count);
    }
}