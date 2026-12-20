class Employee{
    static String company="TCS";
}
class Main{
    public static void main(String[] args){
        Employee e1=new Employee();
        Employee e2=new Employee();
        System.out.println(e1.company);
        System.out.println(e2.company);
        Employee.company="Infosys";
        System.out.println(e2.company);
        System.out.println(e1.company);

    }
}