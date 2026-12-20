class State{
    static int square(int n){
        int r=n*n;
        return r;
    }
}
class Main{
    public static void main(String[] args){
        int result=State.square(5);
        System.out.println(result);
    }
}