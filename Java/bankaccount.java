import java.util.*;
class Bankaccount{
    int accnum;
    String hldrname;
    double balance;
    Bankaccount(int accnum,String hldrname,double balance){
        this.accnum=accnum;
        this.hldrname=hldrname;
        this.balance=balance;
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Account-1 num:");
        int n1=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter account-1 holder name:");
        String s1=sc.nextLine();
        System.out.print("Enter account-1 balance:");
        double d1=sc.nextDouble();
        Bankaccount a1=new Bankaccount(n1,s1,d1);
        System.out.print("Enter Account-2 num:");
        int n2=sc.nextInt();
        sc.nextLine();
        System.out.print("Enter account-2 holder name:");
        String s2=sc.nextLine();
        System.out.print("Enter account-2 balance:");
        double d2=sc.nextDouble();
        Bankaccount a2=new Bankaccount(n2,s2,d2);
        if(a1.balance > a2.balance){
            System.out.print("Account 1"+" "+a1.hldrname+" "+a1.balance);
        }else{
            System.out.print("Account 2"+" "+a2.hldrname+" "+a2.balance);
        }
    }
}












        //System.out.println("Enter Account num:");
        //System.out.print("Enter holder name:");
        //System.out.print("Enter balance:");
        //int n=a1.nextInt();
        //String s=a1.nextLine();
        //double d=a1.nextDouble();
        //Bankaccount ab=new Bankaccount(n,s,d);