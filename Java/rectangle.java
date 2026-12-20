class Rectangle{
    int length;
    int breadth;
    Rectangle(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    void show(){
        int area=length*breadth;
        System.out.println("Area:"+area);
    }
}
class Main{
    public static void main(String[] args){
        Rectangle r=new Rectangle(10,20);
        r.show();
    }
}