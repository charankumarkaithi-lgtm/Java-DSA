class Main{
    public static void main(String[] args){
        char a[]={'c','h','a','r','a','n'};
        String b="hello";
        System.out.println(a[4]);
        String str= new String(a);
        System.out.println(str);
        char[] d=b.toCharArray();
        for(int i=0;i<d.length;i++){
            System.out.println(d[i]);
        }
        
       
    }
}