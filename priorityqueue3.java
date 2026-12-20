class Main{
    public static void main(String[] args){
        int arr[]={10,20,10,20,20,30,40,10,50};
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count==0){
                System.out.println(arr[i]);
            }
        }
    }
}