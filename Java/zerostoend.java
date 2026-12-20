class Zerostoend{
    public static void main(String[] args){
        int a[]={0,5,0,3,2,0,7};
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length-i-1;j++){
                if(a[j]==0 && a[j+1]!=0){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        for(int n:a){
            System.out.print(n+" ");
        }
    }
}