class Employee{
    public int id;
    public String name;
    public double salary;
    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setSalary(double salary){
        this.salary=salary;
    }
    public double getSalary(){
        return salary;
    }
}
class Main{
    public static void main(String[] args){
        Employee e=new Employee();
        e.setId(101);
        e.setName("Charan");
        e.setSalary(4000);
        System.out.println(e.getId());
        System.out.println(e.getName());
        System.out.println(e.getSalary());
    }
}