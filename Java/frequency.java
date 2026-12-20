class Frequency{
    public static void main(String[] args){
        int a[]={10,20,10,30,20,10,50,20,10};
        int freq[]=new int[a.length];
        int visited=-1;
        for(int i=0;i<a.length-1;i++){
            int count=1;
            for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j]){
                    count++;
                    freq[j]=visited;
                }
                if(freq[i]!=visited){
                    freq[i]=count;
                }
            }
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]!=visited){
                System.out.println(a[i]+"  |  "+freq[i]);
            }
        }
    }
}