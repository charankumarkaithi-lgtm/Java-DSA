import java.util.Scanner;
class Palindromestring{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        String str="";
        for(int i=a.length()-1;i>=0;i--){
            str=str+a.charAt(i);
        }
        if(str.equals(a)){
            System.out.println("palindrome string");
        }else{
            System.out.println("not palindrome");
        }
    }
}