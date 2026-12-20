class State{
    private int age;
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }
}
class Main{
    public static void main(String[] args){
        State s1=new State();
        s1.setAge(20);
        System.out.println(s1.getAge());
        State s2=new State();
        s2.setAge(21);
        System.out.println(s2.getAge());

    }
}