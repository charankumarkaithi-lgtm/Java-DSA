class Company{
    String companyname;
    String empname;
    public Company(String companyname,String empname){
        this.companyname=companyname;
        this.empname=empname;
    }
}
class Employee extends Company{
    int salary;
    public Employee(String companyname,String empname,int salary){
        super(companyname,empname);
        this.salary=salary;
    }
    public void show(){
        System.out.println("Compant name:"+companyname);
        System.out.println("Employee name:"+empname);
        System.out.println("Salary:"+salary);
    }
}
class Main{
    public static void main(String[] args){
        Employee e=new Employee("MLRIT","charan",90000);
        e.show();
    }
}