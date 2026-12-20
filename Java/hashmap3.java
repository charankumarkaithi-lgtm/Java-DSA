import java.util.HashMap;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<String,Integer> stds=new HashMap<>();
        System.out.print("enter no of students:");
        int n=sc.nextInt();
        System.out.println("enter names and marks:");
        for(int i=0;i<n;i++){
            String name=sc.next();
            int marks=sc.nextInt();
            stds.put(name,marks);
        }
        System.out.println("enter any student name:");
        String m=sc.next();
        if(stds.containsKey(m)){
            System.out.println("enter marks to be updated:");
            int marks=sc.nextInt();
            stds.put(m,marks);
            System.out.println(stds);
        }else{
            System.out.println("name not found");
        }
    }
}