class State{
    public int  multiply(int a,int b){
        return a*b;
    }
    public int multiply(int a,int b,int c){
        return a*b*c;
    }
    public double multiply(double a,double b){
        return a*b;
    }
}
class Main{
    public static void main(String[] args){
        State s=new State();
        System.out.println(s.multiply(5,5));
        System.out.println(s.multiply(5,5,2));
        System.out.println(s.multiply(5.0,5.0));
    }
}