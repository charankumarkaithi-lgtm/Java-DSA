import java.util.HashMap;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        HashMap<Character,Integer> map=new HashMap<>();
        System.out.println("enter any word:");
        String word=sc.nextLine();
        char n[]=word.toCharArray();
        for(char chars:n){
            if(map.containsKey(chars)){
                map.put(chars,(map.get(chars)+1));
            }else{
                map.put(chars,1);
            }
        }
        for(Map.Entry<Character,Integer>entry:map.entrySet()){
            System.out.println(entry.getKey()+"="+entry.getValue());
        }
    }
}