abstract class Employee{
    String name;
    double salary;
    public Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    abstract public void work();
    public void showDetails(){
        System.out.println("Name:"+name);
        System.out.println("salary:"+salary);
    }
}
class Developer extends Employee{
    public Developer(String name,double salary){
        super(name,salary);
    }
    public void work(){
        System.out.println("Dveloper writes code");
    }
}
class Manager extends Employee{
    public Manager(String name,double salary){
        super(name,salary);
    }
    public void work(){
        System.out.println("Manager manages the team");
    }
}
class Main{
    public static void main(String[] args){
        Employee d=new Developer("charan",50000);
        Employee m=new Manager("chinni",80000);
        d.showDetails();
        d.work();

        m.showDetails();
        m.work();
    }
}