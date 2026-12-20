class Binarysearch{
    public static void main(String[] args){
        int a[]={10,20,30,40,50};
        int low=0;
        int high=a.length-1;
        int key=20;
        while(low<=high){
            int mid=(low+high)/2;
            if(a[mid]==key){
                System.out.println(mid);
                return;
            }else if(a[mid]<key){
                low=mid+1;
            }else if(a[mid]>key){
                high=mid-1;
            }
        }
        System.out.println("element not found");
    }
}