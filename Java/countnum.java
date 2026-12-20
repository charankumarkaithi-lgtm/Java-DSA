class Main{
    public static void main(String[] args){
        int a[]={2,10,20,15,24,5,50,3,60,80};
        int count=0;
        for(int i=0;i<a.length;i++){
            if(a[i]%2==0){
                count++;
            }
        }
        System.out.println(count);
    }
}