class Main{
    public static void main(String[] args){
        int a[]={2,10,20,15,24,5,50,3,60,80};
        int largest=a[0];
        int sec_largest=
        for(int i=1;i<=a.length-1;i++){
            if(a[i]>largest){
                largest=a[i];
            }
        }
        System.out.println("largest:"+largest);
        
    }
}