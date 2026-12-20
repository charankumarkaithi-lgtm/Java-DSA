import java.util.HashMap;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<Integer,Integer> map=new HashMap<>();
        System.out.println("enter no of numbers:");
        int n=sc.nextInt();
        System.out.println("enter numbers:");
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(map.containsKey(num)){
                map.put(num,(map.get(num)+1));
            }else{
                map.put(num,1);
            }
        }
        System.out.println("duplicate elements:");
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            if(entry.getValue()>1){
                System.out.println(entry.getKey());
            }
        }
    }
}