import java.util.*;
class Main{
    public static void main(String[] args){
        ArrayDeque<Integer> stack=new ArrayDeque<>();
        int arr[]={10,20,30,40,50};
        for(int x:arr){
            stack.push(x);
        }
        System.out.println("Array elements:"+Arrays.toString(arr));

        for(int i=0;i<arr.length;i++){
            arr[i]=stack.pop();
        }
        System.out.println("reversed array:"+Arrays.toString(arr));
    }
}