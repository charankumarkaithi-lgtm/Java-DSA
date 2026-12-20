import java.util.ArrayList;
class Main{
    public static void main(String[] args){
        ArrayList<String> cars=new ArrayList<String>();
        cars.add("volvo");
        cars.add("swift");
        cars.add("bmw");
        cars.add("ford");
        System.out.println(cars);
        cars.add(3,"KIA");
        cars.set(1,"Mahindra");
        cars.remove("bmw");
        System.out.println(cars);
        System.out.println(cars.get(3));
        System.out.println(cars.size());
    }
}