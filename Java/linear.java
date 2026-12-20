class Linearsearch{
    public static void main(String[] args){
        int a[]={10,24,60,45,50,20};
        int key=50;
        int found=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==key){
                System.out.println(i);
                return;
            }
        }
        System.out.println("not found");

    }
}