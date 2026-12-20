import java.util.HashMap;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<String,Integer> peoples=new HashMap<>();
        System.out.print("enter no of persons:");
        int n=sc.nextInt();
        System.out.println("enter names and ages:");
        for(int i=0;i<n;i++){
            String name=sc.next();
            int age=sc.nextInt();
            peoples.put(name,age);
        }
        System.out.println(peoples);
    }
}
