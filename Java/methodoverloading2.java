class Calc{
    public void show(int a){
        System.out.println(a);
    }
    public void show(String a){
        System.out.println(a);
    }
    public void show(int a,String b){
        System.out.println(a+" "+b);
    }
}
class Main{
    public static void main(String[] args){
        Calc s=new Calc();
        s.show(4);
        s.show("charan");
        s.show(8,"chinni");
    }
}