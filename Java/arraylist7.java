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
        int temp=0;
        for(int i=0;i<num.size();i++){
            for(int j=i+1;j<num.size();j++){
                if(num.get(j)<num.get(i)){
                    temp=num.get(i);
                    num.set(i,num.get(j));
                    num.set(j,temp);
                }
            }
    }
    System.out.println("sorted array:"+num);
    }
}