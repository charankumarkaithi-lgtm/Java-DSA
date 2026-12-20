class Animal{
    public void sound(){
        System.out.println("animal sound");
    }
    public void sound(String n){
        System.out.println("animal eating");
    }
}
class Dog extends Animal{
    public void sound(){
        System.out.println("dog barks...");
    }
}
class Main{
    public static void main(String[] args){
        Dog d=new Dog();
        d.sound();
        d.sound("loud");
    }
}