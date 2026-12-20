import java.util.Scanner;
    class Main{
        public static void stringg(String str){
            String a="";
            for(int i=str.length()-1;i>=0;i--){
                a=a+str.charAt(i);
            }
            if(str.equals(a)){
                System.out.println("Palindrome String");
            }else{
                System.out.println("not Palindrome String");
        }
    }
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine();
    stringg(str);
}
}