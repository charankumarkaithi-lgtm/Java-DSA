class Shape{
    public void draw(){
    }
}
class Circle extends Shape{
    public void draw(){
        System.out.println("Drawing circle");
    }
}
class Rectangle extends Shape{
    public void draw(){
        System.out.println("Drawing Rectangle");
    }
}
class Main{
    public static void main(String[] args){
        Rectangle r=new Rectangle();
        Circle c=new Circle();
        r.draw();
        c.draw();
    }
}