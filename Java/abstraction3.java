abstract class Bank{
    abstract public void intrestRate();
} 
class SBI extends Bank{
    public void intrestRate(){
        System.out.println("SBI intrest rate is 10%");
    }
}
class HDFC extends Bank{
    public void intrestRate(){
        System.out.println("HDFC intrest rate is 15%");
    }
}
class ICICI extends Bank{
    public void intrestRate(){
        System.out.println("ICICI intrest rate is 20%");
    }
}
class Main{
    public static void main(String[] args){
        SBI s=new SBI();
        HDFC h=new HDFC();
        ICICI c=new ICICI();
        s.intrestRate();
        h.intrestRate();
        c.intrestRate();
    }
}