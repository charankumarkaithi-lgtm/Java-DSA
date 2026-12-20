import java.util.*;
class Main{
    public static void main(String[] args){
        int arr[]={2,4,6,8,10,12};
        int k=3;
        int windsum=0;
        for(int i=0;i<k;i++){
            windsum=windsum+arr[i];
        }
        int maxsum=windsum;
        for(int i=k;i<arr.length;i++){
            windsum=windsum-arr[i-k];
            windsum=windsum+arr[i];
            maxsum=Math.max(maxsum,windsum);
        }
        System.out.println("Max sum:"+maxsum);
    }
}