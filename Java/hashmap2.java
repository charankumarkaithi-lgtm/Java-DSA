import java.util.HashMap;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<String,Integer> stds=new HashMap<>();
        System.out.print("enter no of students:");
        int n=sc.nextInt();
        System.out.println("enter names and ages:");
        for(int i=0;i<n;i++){
            String name=sc.next();
            int age=sc.nextInt();
            stds.put(name,age);
        }
        System.out.println("enter any name:");
        String m=sc.next();
        if(stds.containsKey(m)){
            System.out.println("Name found");
            System.out.println("Age="+stds.get(m));
        }else{
            System.out.println("name not found");
        }
    }
}