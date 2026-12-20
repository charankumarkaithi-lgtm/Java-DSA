class Recursion{
    public static int sum(int start,int end){
        if(start < end){
            return end + sum(start,end-1);
        }else{
            return end;
        }
    }
}
class Main{
    public static void main(String[] args){
        int r=Recursion.sum(5,10);
        System.out.println(r);
    }
}