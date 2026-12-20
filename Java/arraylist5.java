import java.util.ArrayList;
import java.util.*;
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
        int count=0;
        for(int i=0;i<num.size();i++){
            if(num.get(i)%2==0){
                count++;
            }
        }
        System.out.print("Even numbers:"+count);
    }
}