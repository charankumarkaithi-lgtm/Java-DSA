import java.util.HashMap;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<String,Integer> map=new HashMap<>();
        System.out.println("enter no of students:");
        int n=sc.nextInt();
        System.out.println("enter names and marks:");
        for(int i=0;i<n;i++){
            String name=sc.next();
            int marks=sc.nextInt();
            map.put(name,marks);
        }
        int max=0;
        String topper="";
        for(Map.Entry<String,Integer>entry : map.entrySet()){
            if(entry.getValue()>max){
                max=entry.getValue();
                topper=entry.getKey();
            }
        }
        System.out.println("student has highest marks:"+topper+"="+max);
    }
}