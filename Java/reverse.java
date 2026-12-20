class Rstring{
    public void string(String str){
        for(int i=str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }
    }
}
class Main{
    public static void main(String[]args){
        Rstring s=new Rstring();
        s.string("charan");
    }
}