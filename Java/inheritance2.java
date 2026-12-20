class Company{
    String name="ABC";
    public void display(){
        System.out.println("Company Name:"+name);
    }
}
class Employee extends Company{
    int salary=30000;
    public void employee(){
        System.out.println("Salary:"+salary);
    }
}
class Main{
    public static void main(String[] args){
        Employee e=new Employee();
        e.display();
        e.employee();
    }
}