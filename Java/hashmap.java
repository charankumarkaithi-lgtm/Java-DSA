import java.util.HashMap;
class Main{
    public static void main(String[] args){
        HashMap<Integer,String> fruits=new HashMap<Integer,String>();
        fruits.put(10,"banana");
        fruits.put(20,"orange");
        fruits.put(30,"mango");
        fruits.put(40,"apple");
        System.out.println(fruits);
        System.out.println(fruits.get(30));
        fruits.remove(30);
        System.out.println(fruits);
        System.out.println(fruits.containsKey(30));
        System.out.println(fruits.containsValue("banana"));
    }
}