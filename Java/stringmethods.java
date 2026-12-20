class Main{
    public static void main(String[] args){
        String a="java programming";
        String b="Java";
        String c[]=a.split(" ");
        String d="";
        System.out.println(a.charAt(8));
        System.out.println(a.substring(5,12));
        System.out.println(b.equals(a));
        System.out.println(a.equalsIgnoreCase(b));
        System.out.println(a.contains("priog"));
        System.out.println(a.indexOf("p"));
        System.out.println(a.lastIndexOf("m"));
        System.out.println(a.toUpperCase());
        System.out.println(a.toLowerCase());
        System.out.println(a.trim());
        for(String n:c){
        System.out.print(n);
        }
        System.out.println(a.concat(" "+b));
        System.out.println(d.isEmpty());
    }
}