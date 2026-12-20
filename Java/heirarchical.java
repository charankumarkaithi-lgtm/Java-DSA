class Animal{
    public void eat(){
        System.out.println("Animal is barking");
    }
}
class Dog extends Animal{
    public void bark(){
        System.out.println("Dog is barking");
    }
}
class Puppy extends Animal{
    public void play(){
        System.out.println("Cat is playing");
    }
}
class Main{
    public static void main(String[] args){
        Dog d=new Dog();
        Puppy p=new Puppy();
        d.bark();
        d.eat();
        p.play();
        p.eat();
    }
}