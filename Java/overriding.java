class Animal{
    public void sound(){
        System.out.println("animal sound");
    }
}
class Dog extends Animal{
    public void sound(){
        //super.sound();
        System.out.println("Dog barks");
        
    }
}
class Main{
    public static void main(String[] args){
        Dog d=new Dog();
        d.sound();
    }
}