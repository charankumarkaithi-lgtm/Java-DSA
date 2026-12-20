class Fibonacci{
    public void fibo(int n,int a,int b,int next){
        for(int i=0;i<n;i++){
            System.out.println(a);
            next=a+b;
            a=b;
            b=next;
        }
    }
}
class Main{
    public static void main(String[] args){
        Fibonacci fb=new Fibonacci();
        fb.fibo(7,0,1,0);
    }
}