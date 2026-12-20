import java.util.ArrayList;
import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> num=new ArrayList<Integer>();
        System.out.print("enter no of numbers:");
        int n=sc.nextInt();
        System.out.println("enter numbers:");
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        System.out.print("enter any number:");
        int x=sc.nextInt();
        if(num.contains(x)){
            num.remove(Integer.valueOf(x));
            System.out.println("Array list:"+num);
        }else{
            System.out.println("Element not found");
        }
    }
}