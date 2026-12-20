import java.util.ArrayList;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<String> cars=new ArrayList<String>();
        System.out.print("enter no of car brands:");
        int n=sc.nextInt();
        sc.nextLine();
        System.out.println("enter Car brands:");
        for(int i=0;i<n;i++){
            cars.add(sc.nextLine());
        }
        System.out.println("Array List:"+cars);
    }
}
