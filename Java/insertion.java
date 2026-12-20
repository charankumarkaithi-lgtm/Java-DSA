class Insertion{
    public static void main(String[] args){
        int a[]={5,6,2,4,9,3,1};
        int k=1;
        for(int i=1;i<a.length;i++){
            int key=a[i];
            int j=i-1;
            while(j>=0 && a[j]>key){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=key;
        }
        int r=a[a.length-k];
        System.out.println("Kth largest element is:"+r);
        int b=a[k-1];
        System.out.println("Kth smallest element is:"+b);
        for(int num:a){
            System.out.print(num+" ");
        }   
    }
}