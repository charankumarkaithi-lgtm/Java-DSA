class Stringbuilder{
    public static void main(String[] args){
        String str="Hello";
        StringBuilder sb=new StringBuilder(str);
        sb.append(" world");
        sb.reverse();
        System.out.println(sb);
    }
}