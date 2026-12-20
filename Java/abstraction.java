abstract class Animal{
    abstract public void sound();
    abstract public void eat();
    public void run(){
        System.out.println("Animals are running..");
    }
}
class Dog extends Animal{
    public void sound(){
        System.out.println("Animal sound");
    }
    public void eat(){
        System.out.println("Animal eating");
    }
}
class Main{
    public static void main(String[] args){
        Animal a=new Dog();
        a.sound();
        a.eat();
        a.run();
    }
}
