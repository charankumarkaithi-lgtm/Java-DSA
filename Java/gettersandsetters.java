class Student{
    private String name;
    private int id;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }
}
class Main{
    public static void main(String[] args){
        Student s=new Student();
        s.setName("charan");
        s.setId(20);
        System.out.println(s.getName());
        System.out.println(s.getId());
    }
}