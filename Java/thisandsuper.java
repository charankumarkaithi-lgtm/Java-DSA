class A{
    public A(){
        //super();
        System.out.println("this is A");
    }
    public A(int n){
        //super();
        System.out.println("this is also A");
    }
}
class B extends A{
    public B(){
        super();
        System.out.println("this is B");
    }
    public B(int n){
        this();
        System.out.println("this is also B");
    }
}
class Main{
    public static void main(String[] args){
        B b=new B(4);
    }
}