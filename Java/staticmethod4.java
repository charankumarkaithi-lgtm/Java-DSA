class Calculator{
    static int add(int a,int b){
        return a+b;
    }
    static int sub(int a,int b){
        return a-b;
    }
    static int multiply(int a,int b){
        return a*b;
    }
    static int div(int a,int b){
        return a/b;
    }
}
class Main{
    public static void main(String[] args){
        int a=Calculator.add(10,5);
        System.out.println(a);
        int b=Calculator.sub(10,5);
        System.out.println(b);
        int c=Calculator.multiply(10,5);
        System.out.println(c);
        int d=Calculator.div(10,5);
        System.out.println(d);
    }
}