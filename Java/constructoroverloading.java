import java.util.*;
class Constructor{
    String name;
    Constructor(){
        System.out.println("Name not provided");
    }
    Constructor(String name){
        this.name=name;
        System.out.println("Name:"+name);
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the name:");
        String n=sc.nextLine();
        if(n.isEmpty()){
            Constructor c=new Constructor();
        }else{
            Constructor c=new Constructor(n);
        }
    }
}