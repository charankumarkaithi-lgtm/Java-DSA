import java.util.HashSet;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashSet<Integer> num=new HashSet<Integer>();
        System.out.println("enter no of numbers:");
        int n=sc.nextInt();
        System.out.println("enter numbers:");
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        System.out.println(num);
        System.out.println("Unique elements:"+num.size());
    }
}
