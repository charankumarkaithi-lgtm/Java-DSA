class Calc{
    public int add(int a,int b){
        return a+b;
    }
    public void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
}
class Main{
    public static void main(String[] args){
        Calc c=new Calc();
        int r=c.add(2,4);
        System.out.println(r);
        c.add(2,3,6);
    }
}