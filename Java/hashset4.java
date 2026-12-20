import java.util.HashSet;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashSet<Integer> num1=new HashSet<Integer>();
        HashSet<Integer> num2=new HashSet<Integer>();
        System.out.println("Set 1:");
        System.out.print("enter no of numbers:");
        int n=sc.nextInt();
        System.out.println("enter numbers:");
        for(int i=0;i<n;i++){
            num1.add(sc.nextInt());
        }
        System.out.println("Set 2:");
        System.out.print("enter no of numbers:");
        int m=sc.nextInt();
        System.out.println("enter numbers:");
        for(int i=0;i<m;i++){
            num2.add(sc.nextInt());
        }
        if(num1.retainAll(num2)){
            System.out.println("common elements:"+num1);
        }
    }
}