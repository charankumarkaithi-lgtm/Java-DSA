class Factorial{
    int fact=1;
    public int factorial(int n){
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;

    }
}
class Main{
    public static void main(String[] args){
        Factorial f=new Factorial();
        int result=f.factorial(5);
        System.out.println(result);
    }
}