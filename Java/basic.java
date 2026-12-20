import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long n=sc.nextLong();
        long original=n;
        long digit=0;
        long reverse=0;
        while(n>0){
            digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
        }
        if(original==reverse){
            System.out.println("it is palindrome");
        }else{
            System.out.println("not a palindrome");
        }
            sc.close();  
}
}

