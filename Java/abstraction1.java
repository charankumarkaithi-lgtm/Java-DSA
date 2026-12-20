abstract class Shape{
    abstract public void area();
}
class Circle extends Shape{
    public void area(){
        int r=5;
        System.out.println(3.14*r*r);
    }
}
class Rectangle extends Shape{
    public void area(){
        int l=4;
        int b=4;
        System.out.println(l*b);
    }
}
class Main{
    public static void main(String[] args){
        Shape c=new Circle();
        Shape r=new Rectangle();
        c.area();
        r.area();
    }
}