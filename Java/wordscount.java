import java.util.*;
    class Main{
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            String a=sc.nextLine();
            String words[]=a.split(" ");
            int count=words.length;
            for(String n:words){
            System.out.println(n);
            }
            System.out.println("words:"+count);
        }
    }