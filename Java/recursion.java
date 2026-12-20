class Recursion{
    public static int sum(int k){
        if(k>0){
            return k+sum(k-1);
        }else{
            return 0;
        }
    }
}
class Main{
    public static void main(String[] args){
        int r=Recursion.sum(15);
        System.out.println(r);
    }
}