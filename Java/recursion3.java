class Recursion{
    public static int fact(int n){
        if(n>1){
            return n*fact(n-1);
        }else{
            return 1;
        }
    }
}
class Main{
    public static void main(String[] args){
        int r=Recursion.fact(5);
        System.out.println(r);
    }
}