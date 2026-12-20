class Missingnums{
    public static void main(String[] args){
        int a[]={1,3,5,7,9,11,15,18};
        int max=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
            }
        }
        for(int i=1;i<=max;i++){
            int count=0;
            for(int j=0;j<a.length;j++){
                if(a[j]==i){
                    count++;
                }
            }
        if(count==0){
            System.out.print(i+" ");
        }
    }
}
}