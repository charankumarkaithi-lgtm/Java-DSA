class Main{
    public static void main(String[] args){
        int a[]={1,2,3,4,5,6};
        int sum=0;
        double avg=0;
        for(int i=0;i<=a.length-1;i++){
            sum=sum+a[i];
            avg=(double) sum/a.length;
        }
        System.out.println(avg);
    }
}