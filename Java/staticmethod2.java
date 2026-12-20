class State{
    static void multiply(int a,int b){
        int result=a*b;
        System.out.println(result);
    }
}
class Main{
    public static void main(String[] args){
        State.multiply(12,20);
    }
}