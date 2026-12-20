import java.util.HashSet;
class Main{
    public static void main(String[] args){
        HashSet<String> cars=new HashSet<String>();
        cars.add("volvo");
        cars.add("bmw");
        cars.add("ford");
        cars.add("bmw");
        cars.add("volvo");
        System.out.println(cars.isEmpty());
        System.out.println(cars);
        System.out.println(cars.contains("swift"));
        cars.remove("ford");
        System.out.println(cars);
        System.out.println(cars.size());
        cars.clear();
        System.out.println(cars);
    }
}