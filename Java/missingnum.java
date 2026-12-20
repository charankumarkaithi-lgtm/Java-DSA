class Missingnumber{
    public static void main(String[] args){
        int a[]={1,2,3,5};
        int sum=0;
        int n=5;
        int expected_sum=(n*(n+1))/2;
        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
        }
        int missing_number=expected_sum-sum;
        System.out.println(missing_number);
    }
}