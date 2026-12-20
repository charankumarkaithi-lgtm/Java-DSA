class Static{
    String name;
    int id;
    String clgname="MLRIT";
    Static(String name,int id){
        this.name=name;
        this.id=id;
    }
    void show(){
        System.out.println(name+" "+id+" "+clgname);
    }
}
class Main{
    public static void main(String[] args){
        Static s1=new Static("charan",20);
        Static s2=new Static("chinni",24);
        s1.show();
        s2.show();
    }
}