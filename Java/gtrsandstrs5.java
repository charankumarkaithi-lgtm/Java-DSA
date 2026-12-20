class Bankaccount{
    private String hldrname;
    private double balance;
    public void setName(String hldrname){
        this.hldrname=hldrname;
    }
    public String getName(){
        return hldrname;
    }
    public void setBalance(double balance){
        if(balance>0){
            this.balance=balance;
        }else{
            System.out.println("Inavlid");
        }
    }
    public double getBalance(){
        return balance;
    }
}
class Main{
    public static void main(String[] args){
        Bankaccount ab=new Bankaccount();
        ab.setName("Charan");
        ab.setBalance(-2500);
        System.out.println(ab.getName());
        System.out.println(ab.getBalance());
    }
}