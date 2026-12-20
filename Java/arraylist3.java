import java.util.ArrayList;
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> num=new ArrayList<Integer>();
        System.out.print("enter no of nums:");
        int n=sc.nextInt();
        System.out.println("enter numbers:");
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        int max=num.get(0);
        for(int i=1;i<num.size();i++){
            if(num.get(i)>max){
                max=num.get(i);
            }
        }
        System.out.println("largest number:"+max);
    }
}